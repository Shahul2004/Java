import java.io.*;

class watch
{
    String Brand;
    int Price;
    String model;

public watch(String Brand, int Price, String model)
{
    this.Brand=Brand;
    this.Price=Price;
    this.model=model;

}
String getBrand()
{
    return Brand;
}
int getPrice()
{
    return Price;
}
String getmodel()
{
    return model;
}
}
class watchmain
{
    public static void main(String arg[])
    {
        watch w=new watch("Rolex", 10000, "AX");
        System.out.println("\n------watch Details-----\n");
        System.out.println("Brand :"+w.getBrand());
        System.out.println("Price :"+w.getPrice());
        System.out.println("Model :"+w.getmodel());

    }
}