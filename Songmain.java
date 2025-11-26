import java.util.Scanner;

class Song
{
    int Songid;
    String Songtitle;
    String SongArtiest;
    Float Songrating;
void getSong()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Entre Songid :");
    Songid=in.nextInt();
    System.out.println("Entre Songtitle :");
    Songtitle=in.next();
    System.out.println("Entre SongArtiest :");
    SongArtiest=in.next();
    System.out.println("Entre Songrating :");
    Songrating=Float.parseFloat(in.next());
}
void putSong()
{
    System.out.println("\n ------Song Details------\n");
    System.out.println("Songid="+Songid);
    System.out.println("Songtitle="+Songtitle);
    System.out.println("SongArtiest="+SongArtiest);
    System.out.println("Songrating="+Songrating);
}
}
class Songmain
{
    public static void main(String arg[])
    {
        Song s1=new Song();
        s1.getSong();
        s1.putSong();
        
    }
}