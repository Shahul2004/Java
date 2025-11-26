import java.util.Scanner;

class Med
{
    String Name;
    int Batch;
    String Diseaes;
    Float Prices;
void getMed()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Enter Name=");
    Name=in.next();
    System.out.println("Enter batch no=");
    Batch=in.nextInt();
    System.out.println("Enter disease Name=");
    Diseaes=in.next();
    System.out.println("Enter price=");
    Prices=Float.parseFloat(in.next());
}
void putMed()
{
    System.out.println("Name="+Name);
    System.out.println("Batch="+Batch);
    System.out.println("Diseaes="+Diseaes);
    System.out.println("Prices="+Prices);
}
}
class Medmain
{
    public static void main(String arg[])
    {
        Med m=new Med();
        m.getMed();
        m.putMed();       
    }
}