package workshop;
import java.util.Scanner;
public class Factorial {
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		if(num<0) {
			System.out.println("Invalid input !");
			return;
		}
		int fact=1;
		for(int i=num; i>1; i--) {
			fact*=i;
		}
		System.out.println("Factorial of "+num+" :"+fact);
		
		s.close();
	}
}
