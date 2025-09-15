package NumberSeries;

import java.util.Scanner;

public class Kaprekar {

	public static boolean isKarprekar(int n) {
		
         int sqr=n*n;
		int temp=sqr;
		
		int count=0;
		while(temp!=0) {
			count++;
			temp=temp/10;
		}
		
		int d=1;
		for(int i=1;i<=count/2;i++) {
			d=d*10;
		}
		int f_half=sqr%d;
		int s_half=sqr/d;
		
		
		
		int sum=f_half+s_half;
		return sum==n;
		
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		if(isKarprekar(n))
			 System.out.println("Its Kaprekar");
		else
			System.out.println("Its Not Kaprekar");
		sc.close();
	}

}
