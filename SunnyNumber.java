package NumberSeries;

import java.util.Scanner;

public class SunnyNumber {

	public static boolean isSunny(int n) {

		for (int i = 1; (i * i) <= n; i++) {
			if (i * i == n)
				return true;
		}

		return false;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		n = n + 1;

		if (isSunny(n))
			System.out.println("Its SunnyNumber");
		else
			System.out.println("Its Not SunnyNumber ");
		sc.close();
	}

}
