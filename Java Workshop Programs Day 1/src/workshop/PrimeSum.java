package workshop;
import java.util.Scanner;

public class PrimeSum {
	public static boolean isPrime(int n) {
		for(int i=2; i<n; i++) {
			if(n%i==0) return false;
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter n and m : ");
		int n= s.nextInt();
		int m=s.nextInt();
		int sum=0;
		if(n<=1 && m>n) {
			System.out.println("Invalid Input !");
			return;
		}
		System.out.println("Prime numbers for "+n+" to "+m+" : ");
		for(int i=n; i<=m; i++) {
			if(isPrime(i)) {
				sum+=i;
				System.out.print(i+" ");
			}
		}
		System.out.println("The sum of prime numbers : "+sum);
		s.close();
	}
}
