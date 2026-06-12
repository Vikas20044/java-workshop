package workshop;
import java.util.Scanner;
public class LargestThree {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter 3 numbers ");
		
		int n1=s.nextInt();
		int n2=s.nextInt();
		int n3=s.nextInt();
		int large,secondLarge;
		
		if(n1>n2 && n1>n3) {
			large = n1;
			secondLarge = n2;		
		}
		else {
			large = n2;
			secondLarge = n3;
		}
		if(n3>large) {
			large = n3;
			secondLarge = large;		
		}
		else if(n3>secondLarge){
			secondLarge = n3;
		}
		System.out.println("Largest : "+large+" Second Largest : "+secondLarge);
		s.close();
	}
}
