package NumberSeries;

import java.util.Scanner;

public class AutoMorphicNumber {

	public static boolean isAuto(int n) {

		int sqr = n * n;

		while (n != 0) {
			int dgt1 = n % 10;
			int dgt2 = sqr % 10;

			if (dgt1 != dgt2) {
				return false;
			}
			n = n / 10;
			sqr = sqr / 10;
		}

		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		
		if(isAuto(n))
			System.out.println("Its AutoMorphicNumber");
		else
			System.out.println("Its Not AutoMorphicNumber");
		sc.close();
	}
}
