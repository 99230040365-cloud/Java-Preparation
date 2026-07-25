import java.util.Scanner;

class main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);

System.out.print("Enter number : ");
int no=sc.nextInt();
 
for (int i=no;i>=1;i--){
	for(int j=no;j>=i;j--){
	    if ((i+j)%2==0){
	        System.out.print("0 ");
	    }else{
	        System.out.print("1 ");
	    }
	}
	System.out.println();
}

}
}