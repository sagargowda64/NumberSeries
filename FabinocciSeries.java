package NumberSeries;

import java.util.Scanner;

public class FabinocciSeries {

	public static void myFabinocci(int n) {
		int n1=0;
		int n2=1;
		
		
		if(n<=0)
			return;
		
		if(n>=1) {
			System.out.print(n1+" ");
		}
		if(n>=2) {
			System.out.print(n2+" ");
		}
	
		for(int i=3;i<=n;i++) {
			int n3=n1+n2;
			n1=n2;
			n2=n3;
			System.out.print(n3+" ");
			
		}
		
	}
	
	
	
	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		myFabinocci(n);
		sc.close();
	}
	

}
