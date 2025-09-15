package NumberSeries;

import java.util.Scanner;

public class PronicNumber {

	
	public static boolean isPronic(int n) {
		
		for(int i=1;i*(i+1)<=n;i++) {
			if(i*(i+1)==n) {
				return true;
			}
		}
		return false;
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		if(isPronic(n))
			System.out.println("Its PronicNumber");
		else
			System.out.println("Its Not PronicNumber");
		sc.close();
	}

}
