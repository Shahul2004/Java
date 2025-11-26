import java.util.Scanner;

class Player
{
    int PlayerId;
    String PlayerName;
    Double Player_ICC_Rank;
    int Player_Match_Played;
    int Player_Run_Score;
void getPlayer()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a PlayerId :");
    PlayerId=in.nextInt();
    System.out.println("Enter a PlayerName :");
    PlayerName=in.next();
    System.out.println("Enter a Player_ICC_Rank :");
    Player_ICC_Rank=Double.parseDouble(in.next());
    System.out.println("Enter a Player_Match_Played :");
    Player_Match_Played=in.nextInt();
    System.out.println("Enter a Player_Run_Score :");
    Player_Run_Score=in.nextInt();    
}
void putPlayer()
{
    System.out.println("\n-------ICC PALYER DETAILS--------\n");
    System.out.println("PlayerId="+PlayerId);
    System.out.println("PlayerName="+PlayerName);
    System.out.println("Player_ICC_Rank="+Player_ICC_Rank);
    System.out.println("Player_Match_Played="+Player_Match_Played);
    System.out.println("Player_Run_Score="+Player_Run_Score);
}
}
class Playermain
{
    public static void main(String arg[])
{
    Player p=new Player();
    p.getPlayer();
    p.putPlayer();
}
}