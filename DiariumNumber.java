package NumberSeries;

import java.util.Scanner;

public class DiariumNumber {

	public static boolean isDiarium(int n) {

		int temp1 = n;
		int temp2 = n;
		int sum = 0;
		int count = 0;

		while (n != 0) {
			count++;
			n /= 10;
		}

		while (temp1 != 0) {
			int dgt = temp1 % 10;
			int product = 1;

			for (int i = 1; i <= count; i++) {
				product *= dgt;
			}
			sum += product;
			temp1 = temp1 / 10;
			count--;
		}

		return temp2 == sum;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		if (isDiarium(n))
			System.out.println("Its DiariumNumber");
		else
			System.out.println("Its Not DiariumNumber");
		sc.close();
	}
}
