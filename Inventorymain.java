import java.util.Scanner;

class Inventory
{
    int InventoryId;
    String InventoryName;
    int MaxofQuantity;
    int CurrentQuantity;
    int Thershold;
void getInventory()
{
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a InventoryId :");
    InventoryId=in.nextInt();
    System.out.println("Enter a InventoryName :");
    InventoryName=in.next();
    System.out.println("Enter a MaxofQuantity :");
    MaxofQuantity=in.nextInt();
    System.out.println("Enter a CurrentQuantity :");
    CurrentQuantity=in.nextInt();
    System.out.println("Enter a Thershold :");
    Thershold=in.nextInt();    
}
void putInventory()
{
    System.out.println("\n ------Inventory Details------\n");
    System.out.println("IventoryId="+InventoryId);
    System.out.println("IventoryName="+InventoryName);
    System.out.println("MaxofQuantity="+MaxofQuantity);
    System.out.println("CurrentQuantity="+CurrentQuantity);
    System.out.println("Thershold="+Thershold);
}
}
class Inventorymain
{
    public static void main(String arg[])
    {
        Inventory i1=new Inventory();
        i1.getInventory();
        i1.putInventory();
        
    }
}