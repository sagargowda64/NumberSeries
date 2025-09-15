package NumberSeries;

import java.util.Scanner;

public class Palyndrome {

	public static boolean isPalyndrome(int n) {
		int rev = 0;
		int temp = n;

		while (n != 0) {
			int dgt = n % 10;
			rev = rev * 10 + dgt;
			n = n / 10;

		}

//		if (temp == rev)
//			return true;
//		else
//			return false;

		return temp == rev;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (isPalyndrome(n))
			System.out.println("Its Palyndrome");
		else
			System.out.println("Its Not Palyndrome ");

		sc.close();

	}

}
