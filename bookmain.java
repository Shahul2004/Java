import java.util.Scanner;

class book {
    private String bname;
    private int price;

public book(String bname,int price)
{
    this.bname=bname;
    this.price=price;

}
public String getbname()
{
    return bname;
}
public int getprice()
{
    return price;
}
}
class bookmain
{
    public static void main(String arg[])
    {
        String bname; int price;
        book[] b=new book[5];
        int maxprice,i;
        for( i=0;i<5;i++)
        {
            Scanner in=new Scanner(System.in);
            System.out.println("Enter book name:");
            bname=in.next();
            System.out.println("Enter book price:");
            price=in.nextInt();
            b[i]=new book (bname,price);
        }
        maxprice=b[0].getprice();
        for (i=1;i<5;i++)
        {
            
            if(b[i].getprice()>maxprice)
            maxprice=b[i].getprice();
        }
        System.out.println("max of price:"+maxprice);
        }
        }
    
