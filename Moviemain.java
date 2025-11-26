import java.util.Scanner;

class Movie
{
    String MovieName;
    Float MovieRating;
    int MovieBudget;
    String MovieDirector;

void getMovie()
{
    Scanner in=new Scanner (System.in);
    System.out.println("Enter a MovieName:");
    MovieName=in.next();
    System.out.println("Enter a MovieRating:");
    MovieRating=Float.parseFloat(in.next());
    System.out.println("Enter a MovieBudget");
    MovieBudget=in.nextInt();
    System.out.println("Enter a MovieDirector:");
    MovieDirector=in.next();
}
void putMovie()
{
    System.out.println("\n------Movie Details------\n");
    System.out.println("MovieName="+MovieName);    
    System.out.println("MovieRating="+MovieRating);    
    System.out.println("MovieBudget="+MovieBudget);    
    System.out.println("MovieDirector="+MovieDirector);    
}
}
class Moviemain
{
    public static void main(String arg[])
    {
        Movie m1=new Movie();
        m1.getMovie();
        m1.putMovie();

    }
}