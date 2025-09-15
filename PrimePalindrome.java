package NumberSeries;

import java.util.Scanner;

public class PrimePalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if(PrimeNumber.isPrime(n) && Palyndrome.isPalyndrome(n)) 
			System.out.println("Its PrimePalyndrome");
		else
			System.out.println("Its Not PrimePalyndrome");

		sc.close();
	}
}
