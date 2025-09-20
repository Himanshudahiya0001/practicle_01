
import java.util.Scanner; 
class Operations 
{ 
public static void main(String[] args) 
{ 
Scanner scan=new Scanner(System.in); 
int a,b; 
System.out.println("enter a"); 
a=scan.nextInt(); 
System.out.println("enter b"); 
b=scan.nextInt(); 
int sum= a+b; 
int subtract= a-b; 
int multiply= a*b; 
int divide= a/b; 
int percentage= (a/b)*100;
System.out.println("Himanshu Saini (24csu350)");
System.out.println("Sum is "+sum); 
System.out.println("Subtraction is "+subtract); 
System.out.println("Multiply is "+multiply);  
System.out.println("Division is "+divide);  
System.out.println("Percentage is "+percentage);
} 
}
