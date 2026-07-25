import java.util.Scanner;

class Main
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);

System.out.println("Enter Month: ");
String st = sc.nextLine();

switch(st)
{
case"April":
case"May":
case"june":
System.out.println("Summer");
break;

case"November":
case"December":
case"January":
case"February":
System.out.println("Winter");
break;

case"July":
case"August":
case"September":
case"October":
System.out.println("Rainy");
break;

case"March":
System.out.println("Spring");
break;

default:
System.out.println("Invalid");
break;
}

}
}