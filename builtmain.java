import java.io.*;

class built
{
    String type;
    Double sqft;
    int rate_per_sqft;
    String place;
void settype(String type)
{
 this.type=type;
}
void setsqft(Double sqft)
{
    this.sqft=sqft;
}
void setrate_per_sqft(int rate_per_sqft)
{
    this.rate_per_sqft=rate_per_sqft;
}
void setplace(String place)
{
    this.place=place;
}
public String gettype()
{
    return type;
}
public Double getsqft()
{
    return sqft;
}
public int getrate_per_sqft()
{
    return rate_per_sqft;
}
public String getplace()
{
    return place;
}
}
class builtmain
{
    public static void main(String arg[])
    {
        built b=new built();
        b.settype("Apartment");
        b.setsqft(880.97);
        b.setrate_per_sqft(15000000);
        b.setplace("Tirunelveli");

        System.out.println("\n------Builting Details------\n");
        System.out.println("type:"+b.gettype());
        System.out.println("sqft:"+b.getsqft());
        System.out.println("rate_per_sqft:"+b.getrate_per_sqft());
        System.out.println("place:"+b.getplace());

    
    }
}

