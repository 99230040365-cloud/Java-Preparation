import java.util.Scanner;
class Main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter Number : ");
int no=sc.nextInt();
if(no>=0 && no<10){
	System.out.println("Single digit = " +no);
}
else if(no>=10 && no<100){
	System.out.println("Double digit = " +no);

}
else if(no>=100 && no<1000){
	System.out.println("Triple digit = " +no);
}
else{
	System.out.println("Four digits = " +no);
}
}
}