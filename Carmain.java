import java.util.Scanner;

class Car
{
    int CarId;
    int No_Test_Conducted;
    int No_Test_Passed;
    String Brand;
    String Environment;
    String Grade;
void getCar()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Ente a CarId :");
    CarId=in.nextInt();
    System.out.println("Enter a No_Test_Conducted :");
    No_Test_Conducted=in.nextInt();
    System.out.println("Ente a No_Test_Passed :");
    No_Test_Passed=in.nextInt();
    System.out.println("Enter a Brand :");
    Brand=in.next();
    System.out.println("Enter a Environment :");
    Environment=in.next();    
}
void putCar()
{
    System.out.println("\n -------AUTONOMOUS CAR DETAILS--------\n");
    System.out.println("CarId="+CarId);
    System.out.println("No_Test_Conducted="+No_Test_Conducted);
    System.out.println("No_Test_Passed="+No_Test_Passed);
    System.out.println("Brand="+Brand);
    System.out.println("Environment="+Environment);
}
}
class Carmain
{
    public static void main(String arg[])
    {
        Car c=new Car();
        c.getCar();
        c.putCar();
    }
}