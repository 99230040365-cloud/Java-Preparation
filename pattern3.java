import java.util.Scanner;

class main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);

System.out.print("Enter number : ");
int no=sc.nextInt();

for (int i=1;i<=no;i++){
	for(int j =1;j<=i;j++){
		System.out.print(j+" ");
	}
	System.out.println();
}
for (int k=no;k>=1;k--){
	for(int l =1;l<=k-1;l++){
		System.out.print(l+" ");
	}
	System.out.println();

}
}
}