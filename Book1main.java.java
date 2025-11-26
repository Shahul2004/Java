import java.util.Scanner;

class Book1  {
    private String bname;
    private int price;

    public Book1(String bname, int price) {
        this.bname = bname;
        this.price = price;
    }

    public String getbname() {
        return bname;
    }

    public int getprice() {
        return price;
    }
}

class Book1main 
{
  public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        Book1[] b = new Book1[5];
        String bname;
        int price, sum = 0;

        for (int i = 0; i < 5; i++) 
        {
            System.out.println("Enter book name:");
            bname = in.next();

            System.out.println("Enter book price:");
            price = in.nextInt();
            b[i] = new Book1(bname, price); 

            sum += b[i].getprice(); 
        }

        System.out.println("Sum of prices: " + sum);
    }
}
