import java.util.Scanner;
class Minutes
{
public static void main(String[] args)
{ 
Scanner scan=new Scanner(System.in); 
System.out.println("enter min"); 
double a =scan.nextDouble();
double days=a/24*60;
double month= days/30;
double year=month/12; 
System.out.println("Himanshu Saini (24csu350)"); 
System.out.println("Days are "+days); 
System.out.println("Month are "+month); 
System.out.println("Years are "+year);  
} 
}