package NumberSeries;

import java.util.Scanner;

public class TechNumber {

	public static boolean isTech(int n) {

		int temp = n;
		int count = 0;

		while (n != 0) {
			count++;
			n = n / 10;
		}

		
		
		int d = 1;
		for (int i = 1; i <= count / 2; i++) {
			d = d * 10;
		}

		int firstHalf = temp % d;
		int secHalf = temp / d;

		int sum = firstHalf + secHalf;
		int sqr = sum * sum;

		return sqr == temp;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		if(isTech(n))
			System.out.println("Its TechNumber");
		else
			System.out.println("Its Not TechNumber");
		sc.close();

	}

}
