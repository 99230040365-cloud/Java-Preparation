import java.util.Scanner;

class main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);

System.out.print("Enter number : ");
int no=sc.nextInt();

for (int k=no;k>=1;k--){
	for(int l =1;l<=k;l++){
		System.out.print("* ");
	}
	System.out.println();

}


}
}