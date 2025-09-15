package NumberSeries;

import java.util.Scanner;

public class CountPrime {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		int temp=n;
		int count=0;
		while(n!=0) {
			int dgt=n%10;
			if(PrimeNumber.isPrime(dgt)) {
				count++;
			}
			n=n/10;
		}
		
		
		System.out.println("Number Of Prime digits in "+temp +" is "+count);
		sc.close();
	}

}
