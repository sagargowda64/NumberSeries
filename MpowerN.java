package NumberSeries;

import java.util.Scanner;

public class MpowerN {

	public static int m_poewer_n(int m,int n) {
		int product=1;
		for(int i=1;i<=n;i++) {
			
			product*=m;
			
		}
		return product;
		
	}
	
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of M ");

		int m = sc.nextInt();
		
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		
		System.out.println(m+"^"+n+" = "+m_poewer_n(m, n));
		
	
		sc.close();
	
	}

}
