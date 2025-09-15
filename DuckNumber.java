package NumberSeries;

import java.util.Scanner;

public class DuckNumber {

	public static boolean isDuck(int n) {

		while (n != 0) {
			int dgt = n % 10;
			if (dgt == 0) {
				return true;
			}

			n = n / 10;
		}

		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		if (isDuck(n))
			System.out.println("Its DuckNumber");
		else
			System.out.println("Its Not DuckNumber");
		sc.close();

	}
}
