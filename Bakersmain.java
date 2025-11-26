import java.util.Scanner;

class Bakers {
    private int BakerId;
    private String BakerName;
    private String BakerBClass;
    private float BakerRating;
    private boolean BakerDelivery;

   
    void getBakers() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Baker ID: ");
        BakerId = in.nextInt();

        System.out.print("Enter Baker Name: ");
        BakerName = in.next();

        System.out.print("Enter Baker Class: ");
        BakerBClass = in.next();

        System.out.print("Enter Baker Rating: ");
        BakerRating = in.nextFloat();

        System.out.print("Is Delivery Available (true/false): ");
        BakerDelivery = in.nextBoolean();
    }

    
    void putBakers() {
        System.out.println("\n--- Baker Details ---");
        System.out.println("Baker ID: " + BakerId);
        System.out.println("Baker Name: " + BakerName);
        System.out.println("Baker Class: " + BakerBClass);
        System.out.println("Baker Rating: " + BakerRating);
        System.out.println("Delivery Available: " + BakerDelivery);
    }
}
class Bakersmain{
public static void main(String[] args) {
Bakers B1 = new Bakers();
B1.getBakers();
B1.putBakers();
    }

}