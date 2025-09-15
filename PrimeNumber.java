package NumberSeries;

import java.util.Scanner;

public class PrimeNumber {

	public static boolean isPrime(int n) {

		if (n <= 1) {
			return false;
		} else {
			for (int i = 2; i < n; i++) {
				if (n % i == 0) {
					return false;

				}
			}
		}

		return true;

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (isPrime(n))
			System.out.println(n + " is Prime");
		else
			System.out.println(n + " is NOt Prime");

		sc.close();
	}

}
