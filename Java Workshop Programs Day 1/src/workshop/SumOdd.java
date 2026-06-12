package workshop;
import java.util.Scanner;
public class SumOdd {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n= s.nextInt();
		int sum=0;
		if(n<=2 && n>0) sum=1;
		
		else for(int i=1; i<=n; i+=2) sum+=i;
		
		System.out.println("Sum of all odd numbers from 1 to "+n+" : "+sum);
		s.close();
	}
}
