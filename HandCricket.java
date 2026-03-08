import java.util.Scanner;

class Player{
    String name;
    int jerseyNo;
    String teamName;
    int runs;
    // int wickets;
    int ballsFaced;

    Player(String name,int jerseyNo,String teamName){
        this.name=name;
        this.jerseyNo=jerseyNo;
        this.teamName=teamName;
        this.runs=0;
        // this.wickets=0;
        this.ballsFaced=0;
    }

    void displayPlayerInfo(){
        System.out.println("Player Name : "+name+"\nJersey No : "+jerseyNo+"\nTeam Name : "+teamName+"\nTotal Runs : "+runs+"\nBalles Faced :"+ballsFaced);
    }
}

class Match extends Player{

 
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[41m";
    static final String GREEN = "\u001B[42m";
    static final String YELLOW = "\u001B[43m";


    static Scanner in=new Scanner(System.in);

    Match(String name,int jerseyNo,String teamName){
        super(name,jerseyNo,teamName);
    }
    // int playerScore;
    // int computerScore;
    int[] choices={0,1,2,3,4,5,6};
    int score=0,playerChoice,computerChoice,botScore=0,ballsCount=0;
    boolean isNotFreeHit=true;
    int startBatting(boolean isChasing){
            System.out.println(RED+"=== It's Batting Time ==="+RESET);
            // System.out.println("Runs Available : 1-6\notherwise it'll be considered as defence");
            do{
                System.out.print("Enter your run : ");
                playerChoice=in.nextInt();
                int index=(int) Math.floor(Math.random()*choices.length);
                computerChoice = choices[index];
                System.out.println("Computer Bowls : "+computerChoice);
                if(playerChoice==computerChoice&&playerChoice!=0){
                    System.out.println("====================================");
                    System.out.println(RED+"Oops ! you got out by "+score+" runs"+RESET);
                    System.out.println("====================================");
                    break;
                }
                ballsFaced++;
                if(playerChoice>0&&playerChoice<4){
                    System.out.println(playerChoice+" is good but try to get Maximum (6 or 4)");
                }
                else if(playerChoice==4){
                    System.out.println("Elegent shot ! 4 runsss....");
                }
                else if(playerChoice==6){
                    System.out.println("Woow ! What a Sixer...it's out of Park");
                }
                else{
                    System.out.println("Solid Defence try to get runs");
                    continue;
                }
                score+=playerChoice;
                if(computerChoice==0){
                    isNotFreeHit=false;
                    System.out.println(RED+"It's a No-ball Bowled by Bot"+RESET);
                    System.out.println(GREEN+"Maximize the Free Hit"+RESET);
                    continue;
                }
                System.out.println("=============================");
                System.out.println(YELLOW+"You're Current Runs : "+score+RESET);
                System.out.println("=============================");
                if(isChasing){
                    if(score>botScore){
                        System.out.println("=============================");
                        System.out.println(GREEN+"Yeah ! You've Chased it Won"+RESET);
                        System.out.println("=============================");
                        break;
                    }
                    System.out.println("=============================================================");
                    System.out.println(YELLOW+"You Need to Chase "+(botScore-score)+" to Win"+RESET);
                    System.out.println("=============================================================");
                }
                isNotFreeHit=true;
            }while(computerChoice!=playerChoice&&isNotFreeHit);
            runs=score;
        return score;
    }

    int startBowling(boolean isDefending){
            boolean isNotFreeHit=true;
            System.out.println(RED+"=== It's Bowling Time ==="+RESET);
            do{
                System.out.print("Enter your ball : ");
                playerChoice=in.nextInt();
                int index=(int) Math.floor(Math.random()*choices.length);
                computerChoice = choices[index];
                System.out.println("Computer runs : "+computerChoice);
                System.out.println("You bowled : "+playerChoice);
                if(isNotFreeHit){
                    if(playerChoice==computerChoice){
                        if(score==botScore){
                            System.out.println("======================================");
                            System.out.println("Match tied...Play Again as Super Over");
                            System.out.println("======================================");
                            break;
                        }
                        System.out.println("============================================================================");
                        System.out.println(GREEN+"Hooraay ! you've taken wicket of Bot within "+botScore+" runs"+RESET);
                        System.out.println("=============================================================================");
                        break;
                    }
                }
                if(playerChoice>6){
                    System.out.println(YELLOW+"Wide Ball"+RESET);
                    botScore+=1;
                }
                else if(playerChoice<1){
                    System.out.println(RED+"No Ball ! Free Hit"+RESET);
                    botScore+=computerChoice;
                    isNotFreeHit=false;
                    continue;
                }
                botScore+=computerChoice;
                if(botScore>score&&isDefending){
                    System.out.println("==============================================");
                    System.out.println(RED+"Oops ! Bot Won by "+(botScore-score)+"runs..."+RESET);
                    System.out.println("==============================================");
                    break;
                }
                System.out.println("==================================");
                System.out.println(YELLOW+"Current Computer Runs : "+botScore+RESET);
                System.out.println("==================================");
                if(isDefending){
                    System.out.println("================================================");
                    System.out.println(YELLOW+"You've "+(score-botScore)+"runs to defend"+RESET);
                    System.out.println("================================================");
                }
                isNotFreeHit=true;
            }while(computerChoice!=playerChoice);
        return botScore;
    }

    void displayBattingRules(){
        System.out.println(RED+"=== Rules for Batting ==="+RESET);
        System.out.println("1. 0 => Will be Considered as pure defence (Always Not Out)");
        System.out.println("and it'll not get out you from innings");
        System.out.println("2. Runs Available : 1,2,3,4,6 only");
        System.out.println("3. Other runs will be considered as defence it'll get Out");
        System.out.println("===========================================");
    }

    void displayBowlingRules(){
        System.out.println(RED+"=== Rules for Bowling ==="+RESET);
        System.out.println("1. Bowling options : 1-6 only");
        System.out.println("2. If you bowl 0 it'll considered as No-Ball");
        System.out.println("3. If your choice and bowling choice is similar you got Out");
        System.out.println("4. If you bowl more than 6 it'll considered as Wide Ball");
        System.out.println("=========================================================="); 
    }
}

class MatchPreparation extends Match{
    int runs,botRuns;
    boolean tossWon;
    int mode;
    int[] ScoreBoard=new int[2];
    MatchPreparation(String name,int jerseyNo,String teamName){
        super(name,jerseyNo,teamName);
    }
    void matchStart(){
        System.out.println(GREEN+"Welcome to MAN vs BOT Tournament"+RESET);
        System.out.println(GREEN+"=========== Rules & Regulations ==========="+RESET);
        displayBattingRules();
        displayBowlingRules();
        System.out.println(YELLOW+"=== Toss Time ==="+RESET);
        System.out.println("0 => Heads \n1 => Tails");
        System.out.print("Enter your choice : ");
        int tossChoice=in.nextInt();
        if(spinCoin()==tossChoice){
            tossWon=true;
            System.out.println(GREEN+"Congrats "+name+" Won the Toss !"+RESET);
            mode=electPlayMode(tossWon);
            if(mode==1){
                System.out.println(YELLOW+name+" Elected to Bat First"+RESET);
               
                
            }
            else{
                 System.out.println(YELLOW+name+" Elected to Bowl First"+RESET);
            }
        }
        else{
            tossWon=false;
            System.out.println(RED+"Opps ! Bot Won the Toss !"+RESET);
            mode=electPlayMode(tossWon);
            if(mode==1){
                 System.out.println(YELLOW+"Bot Elected to Bowl First"+RESET);
                
            }
            else{
                System.out.println(YELLOW+"Bot Elected to Bat First"+RESET);
               
                
            }
        }
        if(mode==1){
            score=0;
            ScoreBoard=firstBatting();
            showMatchSummary();
        }
        else{
            botScore=0;
            ScoreBoard=firstBowling();  
            showMatchSummary();
        }

    }   
   
    void showMatchSummary(){
        int myScore=ScoreBoard[0];
        int BotScore=ScoreBoard[1];
        System.out.println(YELLOW+"=== Post Match Presentation ==="+RESET);
        System.out.println(YELLOW+"=== Player Info ==="+RESET);
        displayPlayerInfo();
        System.out.println(YELLOW+"=== Toss Details ==="+RESET);
        if(tossWon){
            System.out.println("Toss Won by "+name);
        }
        else{
            System.out.println("Toss Won by Bot");
        }
        if(mode==1){
            System.out.println("Elected to Bowl First ");
        }
        else{
            System.out.println("Elected to Bat First");
        }
        System.out.println(YELLOW+"=== Score Details ==="+RESET);
        System.out.println(name +" Score : "+myScore);
        System.out.println("Bot Score : "+botScore);
        System.out.println(YELLOW+"=== Final Result ==="+RESET);
        if(myScore>botScore){
            System.out.println(GREEN+name+" Won the Match"+RESET);
        }
        else{
            System.out.println(RED+"Bot Won the Match"+RESET);
        }


    }
     int[] firstBatting(){
        runs=startBatting(false);
        botRuns=startBowling(true);
        return new int[]{runs,botRuns};
        // matchSummary();
        // System.out.println("MYScore :"+runs+"BotScore :"+botRuns);

    }
    int[] firstBowling(){
        botRuns=startBowling(false);
        runs=startBatting(true);
        return new int[]{runs,botRuns};

        // System.out.println("MYScore :"+runs+"BotScore :"+botRuns);
    }
    int spinCoin(){
        return (int) Math.floor(Math.random()*2);
    }

    int electPlayMode(boolean result){
        
        if(result){
            System.out.println("1 => Batting\n2 => Bowling");
            System.out.print("Enter your option :" );
            mode=in.nextInt();
        }
        else{
            mode=(int) Math.floor(Math.random()*2);
        }
        return mode;
    }


}


public class HandCricket {
    public static void main(String[] args) {
        
        Scanner in=new Scanner(System.in);

        System.out.print("Enter player Name : ");
        String name=in.nextLine();
        System.out.print("Enter Jersey No : ");
        int jerseyNo=in.nextInt();
        System.out.print("Enter Team Name : ");
        in.nextLine();
        String teamName=in.nextLine();
        MatchPreparation m=new MatchPreparation(name, jerseyNo, teamName);
        System.out.println("Player Created Successfully");
        m.matchStart();

    }
}
