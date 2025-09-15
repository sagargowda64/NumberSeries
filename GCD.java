package NumberSeries;

import java.util.Scanner;

public class GCD {

	
	public static int  myGCD(int a,int b) {
		
		int gcd=1;
		
		for(int i=1;i<=a && i<=b;i++) {
			if(a%i==0 && b%i==0) {
				gcd=i;
			}
		}
		return gcd;
		
	}
	

    public static int myGCD_aproach2(int a, int b) {
        // Handle cases where one number is 0
        if (a == 0) return b;
        if (b == 0) return a;

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value Of a ");

		int a= sc.nextInt();
		System.out.println("Enter The Value Of b ");

		int b= sc.nextInt();
		
		System.out.println(myGCD(a, b));
		
		System.out.println(myGCD_aproach2(a, b));
		
		sc.close();
		

	}

}
