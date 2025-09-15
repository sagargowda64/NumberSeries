package NumberSeries;

import java.util.Scanner;

public class PerfectNumber {

	
	public static boolean isPerfect(int n) {

		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
	return sum==n;
		
		
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		
		if(isPerfect(n))
			System.out.println("Its Perfect Number");
		else
			System.out.println("Its Not Perfect Number");

		sc.close();
	}

}
