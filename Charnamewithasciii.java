import java.util.Scanner;

class Main
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a character: ");
char ch = sc.nect().CharAt(0);
int as=ch;
if (as>=65 && as<=90)
System.out.println("Capital Alphabet");

else if (as>=97 && as<=122)
System.out.println("Small Alphabet");

if (as>=48 && as<=57)
System.out.println("number");

if ((as>=33 && as<=47) || (as>=58 && as<=64) || (as>=91 && as<=96) || (as>=123 && as<=126))
System.out.println("Symbol");
}
}