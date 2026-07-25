import java.util.Scanner;
class Main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter Character : ");
char ch = sc.next().charAt(0);
int as=ch;
System.out.println("Ascii value for "+ch+" is "+as);

}
}