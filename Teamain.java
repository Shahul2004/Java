import java.time.LocalTime;

class Tea
{
    int TeaRate;
    String Flavour;
    String Snacks;
    LocalTime Time;
void setTeaRate(int TeaRate)
{
    this.TeaRate=TeaRate;
}
void setFlavour(String Flavour)
{
    this.Flavour=Flavour;
}
void setSnacks(String Snacks)
{
    this.Snacks=Snacks;
}
void setTime(LocalTime Time)
{
    this.Time=Time;
}
int getTeaRate()
{
    return TeaRate;
}
String getFlavour()
{
    return Flavour;
}
public String getSnacks()
{
    return Snacks;
}
public LocalTime getTime()
{
    return Time;
}
}
class Teamain
{
    public static void main(String arg[])
    {
        Tea t=new Tea();
        t.setTeaRate(10);
        t.setFlavour("RoseTea");
        t.setSnacks("Biscut");
        t.setTime(LocalTime.now());
        
        System.out.println("TEA DETAILS");
        System.out.println("TeaRate: " + t.getTeaRate());
        System.out.println("Flavour: " + t.getFlavour());
        System.out.println("Snacks: " + t.getSnacks());
        System.out.println("Time: " + t.getTime());

        
    }
}


        




