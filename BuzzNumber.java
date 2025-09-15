package NumberSeries;

import java.util.Scanner;

public class BuzzNumber {

	
	public static boolean isBuzz(int n) {
		if(n%10==7 || n%7==0)
			return true;
		
		return false;
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		if(isBuzz(n))
		     System.out.println("Its BuzzNumber");
		else
			System.out.println("Its Not BuzzNumber");
		sc.close();
	}
}
