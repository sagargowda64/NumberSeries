package NumberSeries;

import java.util.Scanner;

public class Reverse {

	public static int reverse(int n) {

		int rev=0;
		while(n!=0) {
			int dgt=n%10;
			rev=rev*10+dgt;
			n=n/10;
		}
	return rev;
	}
	
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		System.out.println(reverse(n));
		
		sc.close();
	}

}
