package NumberSeries;

import java.util.Scanner;

public class StrongNumber {

	public static boolean isStrong(int n) {

		int sum = 0;
		int temp = n;
		while (n != 0) {
			int fact = 1;
			int dgt = n % 10;
			for (int i = 1; i <= dgt; i++) {
				fact *= i;
			}
			sum += fact;
			n = n / 10;
		}

	return sum==temp;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (isStrong(n))
			System.out.println("Its StrongNumber");
		else
			System.out.println("Its Not StrongNumber");
		sc.close();
	}
}
