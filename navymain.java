import java.util.Scanner;

class navy
{
    int VessalID;
    int No_Vessal_Plant;
    int No_Vessal_Completed;
    String VessalName;
    String VessalPurpose;
    String Classification;
void getVessal()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a VessalId :");
    VessalID=in.nextInt();
    System.out.println("Enter a No_Vessal_Plant :");
    No_Vessal_Plant=in.nextInt();
    System.out.println("Enter a No_Vessal_Completed :");
    No_Vessal_Completed=in.nextInt();
    System.out.println("Enter a VessalName :");
    VessalName=in.next();
    System.out.println("Enter a VessalPurpose :");
    VessalPurpose=in.next();
    System.out.println("Enter a Classification :");
    Classification=in.next();
}
void putVessal()
{
    System.out.println("\n------Navy Vessal Details ------\n");
    System.out.println("VessalID="+VessalID);
    System.out.println("No_Vessal_Plant="+No_Vessal_Plant);    
    System.out.println("No_Vessal_Completed="+No_Vessal_Completed);    
    System.out.println("VessalName="+VessalName);    
    System.out.println("VessalPurpose="+VessalPurpose);    
    System.out.println("Classification="+Classification);
}    
}
class navymain
{
    public static void main(String arg[])
    {
        navy n=new navy();
        n.getVessal();
        n.putVessal();
        
    }
}