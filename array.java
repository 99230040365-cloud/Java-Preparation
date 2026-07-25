import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc= new Scanner(System.in);
		int no=sc.nextInt();
		int num=1;
		int arr[][][] =new int [no][no][no];
		for(int m=0;m<no;m++){
		    System.out.println("Matrix : "+m);
		    for(int i=0;i<no;i++){
		        for(int j =0;j<no;j++){
		            arr[m][i][j]=num++;
		            System.out.print(arr[m][i][j]+" ");
		        }
		        System.out.println();
		    }
		}
		

	}
}
