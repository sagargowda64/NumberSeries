package NumberSeries;

import java.util.Scanner;

public class SPY_Number {

	public static boolean spy(int n) {
		int sum = 0;
		int prosuct = 1;
		while (n != 0) {
			int dgt = n % 10;
			sum += dgt;
			prosuct *= dgt;
			n = n / 10;
		}

		return sum == prosuct;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (spy(n)) {
			System.out.println("Its Spy Number");

		} else {
			System.out.println("Its Not Spy Number");
		}

		sc.close();

	}

}
