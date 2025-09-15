package NumberSeries;

import java.util.Scanner;

public class HappyNumber {
	
	
	public static boolean isHappy(int n) {

		while(n!=1 && n!=4) {
			int sum=0;
			while(n!=0) {
				int dgt=n%10;
				int sqr=dgt*dgt;
				sum+=sqr;
				n=n/10;
			}
			n=sum;
		}
		
		return n==1;
			
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		
		if(isHappy(n))
			System.out.println("Its HappyNumber");
		else
			System.out.println("Its Not HappyNumber");
		sc.close();
	}
	

}
