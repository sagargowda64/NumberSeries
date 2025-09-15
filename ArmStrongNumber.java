package NumberSeries;

import java.util.Scanner;

public class ArmStrongNumber {

	public static boolean isArmStrong(int n) {

		int temp1 = n;
		int temp2 = n;
		int count = 0;
		int sum = 0;

		while (n != 0) {
			count++;
			n = n / 10;
		}

		while (temp1 != 0) {
			int product = 1;
			int dgt = temp1 % 10;
			for (int i = 1; i <= count; i++) {
				product *= dgt;
			}
			sum += product;
			temp1 = temp1 / 10;
		}

		return temp2 == sum;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (isArmStrong(n))
			System.out.println("Its ArmStrongNumber");
		else
			System.out.println("Its Not ArmStrongNumber");
		sc.close();
	}

}
