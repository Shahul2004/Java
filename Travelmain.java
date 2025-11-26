import java.util.Scanner;

class Travel
{
  int RegNo;
  int Age;
  String Package_Type;
  Float Prices;
  String Flight_Facilities;

void getTravel()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Ente a RegNo :");
    RegNo=in.nextInt();
    System.out.println("Enter a Age :");
    Age=in.nextInt();
    System.out.println("Ente a Package_Type :");
    Package_Type=in.next();
    System.out.println("Enter a Prices :");
    Prices=Float.parseFloat(in.next());
    System.out.println("Enter a Flight_Facilities :");
    Flight_Facilities=in.next();    
}
void putTravel()
{
    System.out.println("\n -------FLIGHT TRIP DETAILS--------\n");
    System.out.println("RegNo="+RegNo);
    System.out.println("Age="+Age);
    System.out.println("Package_Type="+Package_Type);
    System.out.println("Prices="+Prices);
    System.out.println("Flight_Facilities="+Flight_Facilities);
}
}
class Travelmain
{
    public static void main(String arg[])
    {
        Travel t=new Travel();
        t.getTravel();
        t.putTravel();
    }
}
