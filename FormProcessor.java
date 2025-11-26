public class FormProcessor 
{
public static void main(String[] args) 
{
if (args.length > 0) 
{
String name = args[0];
System.out.println("Hello from Java! Processing form for: " + name);
} 
else 
{
System.out.println("No name provided. Please provide a name as a command-line argument.");
}
}
}