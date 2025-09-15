package NumberSeries;

import java.util.Scanner;

public class Special2digit {

	public static boolean special(int n) {
		int temp = n;
		int sum = 0;
		int prosuct = 1;
		while (n != 0) {
			int dgt = n % 10;
			sum += dgt;
			prosuct *= dgt;
			n = n / 10;
		}

		return sum + prosuct == temp;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (special(n)) {
			System.out.println("Its a Special 2 digit Number");
		} else {
			System.out.println("Its a Not Special 2 digit Number");
		}

		sc.close();

	}

}
