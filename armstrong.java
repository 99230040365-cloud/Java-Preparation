import java.util.Scanner;

class main{

public static void main(String args[]){

Scanner sc=new Scanner(System.in);

int no = sc.nextInt();
int sum =0,a=0,m=0;
m=no;
while (no>0){
	a=no%10;
	sum+=(a*a*a);
	no = no/10;
}
if (sum==m){
	System.out.println("Armstrong Number");
} else{
	System.out.println("Not Armstrong Number");
}
}
}