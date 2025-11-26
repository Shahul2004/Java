import java.io.*;
interface Area
{
    final static float pi=3.14f;
    float compute(float x,float y);

}
class  rectangle implements Area
{
    public float compute(float x,float y)
{
    return(x*y);
}
}
class circle implements Area
{
    public float compute(float x,float y)
{
    return(pi*x*x);
}
}
class test
{
    public static void main(String arg[])
    {
        rectangle r=new rectangle();
        circle c=new circle();
        Area a;
        a=r;
        System.out.println("Rectangle="+a.compute(10,20));
        a=c;
        System.out.println("Circle="+a.compute(10,0));

    }
}