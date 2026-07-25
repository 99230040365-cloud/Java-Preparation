import java.util.Scanner;

class main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);

System.out.print("Enter number : ");
int no=sc.nextInt();

for (int i=1;i<=no;i++){
	for(int j=i;j<=no;j++){
		if(i==1 || j==1 || i==no ||j==no){
			System.out.print(" * ");
		}else{
			System.out.print("   ");
		}
	}
	System.out.println();
}

}
}
