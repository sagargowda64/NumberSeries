package NumberSeries;

import java.util.Scanner;

public class Nth_Fabinocci {
	
	
	public static int nthfabi(int n) {
		
		int n1=0; int n2=1;
		if(n==1)
			return n1;
		if(n==2)
			return n2;
		int n3=0;
		for(int i=3;i<=n;i++) {
			n3=n1+n2;
			n1=n2;
			n2=n3;
		}
		return n3;		
		
		
	}
	

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of N ");

		int n = sc.nextInt();
		System.out.println(nthfabi(n));
		sc.close();
	}

}
