import java.util.Scanner;
class Rev
{
public static void main(String[] arg) 
{ 
Scanner scan=new Scanner(System.in);   
System.out.println("Enter a number");
int n =scan.nextInt();
int reverse=0;
while(n>0) 
{ int digit = n % 10;  
reverse = reverse*10+digit;  
n=n/10; 

}
System.out.println("Himanshu Saini(24csu350)");
System.out.println("reverse number is " +reverse);
}
}