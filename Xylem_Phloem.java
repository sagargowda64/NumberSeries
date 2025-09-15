package NumberSeries;

import java.util.Scanner;

public class Xylem_Phloem {

	public static boolean isXylem_Phloem(int n) {

		int exstream = n % 10;
		int mean = 0;
		n = n / 10;
		while (n > 9) {
			int dgt = n % 10;
			mean += dgt;
			n = n / 10;

		}

		exstream += n;

		return exstream == mean;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();

		if (isXylem_Phloem(n))
			System.out.println("Its Xylem");
		else
			System.out.println("Its Phloem");
		sc.close();
	}

}
