import java.util.Scanner;

class Institution
{
    int InstitutionId;
    String InstitutionName;
    int No_Student_Placed;
    int No_Student_Clear;
    String Location;
    String Grade;
void getInstitution()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a InstitutionId :");
    InstitutionId=in.nextInt();
    System.out.println("Entre a InstitutionName :");
    InstitutionName=in.next();
    System.out.println("Enter a No_Student_Placed :");
    No_Student_Placed=in.nextInt();
    System.out.println("Entre a No_Student_Clear :");
    No_Student_Clear=in.nextInt();
    System.out.println("Entre a Location:");
    Location=in.next();
    System.out.println("Enter a Grade:");
    Grade=in.next();
}
void putInstitution()
{
    System.out.println("\n-------Institution Details--------\n");
    System.out.println("InstitutionId="+InstitutionId);
    System.out.println("InstitutionName="+InstitutionName);
    System.out.println("No_Student_Placed="+No_Student_Placed);
    System.out.println("No_Student_Clear="+No_Student_Clear);
    System.out.println("Location="+Location);
    System.out.println("Grade="+Grade);
}
}
class Institutionmain
{
    public static void main(String arg[])
    {
        Institution i1=new Institution();
        i1.getInstitution();
        i1.putInstitution();
    }
}
    
    