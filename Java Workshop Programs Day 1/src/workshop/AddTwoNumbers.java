package workshop;
import java.util.Scanner;
public class AddTwoNumbers {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter two numbers : ");
		int num1 = s.nextInt();
		int num2 = s.nextInt();
		
		System.out.println("Num 1 : "+num1+" Num 2 : "+num2);
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		
		System.out.println("Two numbers after swaping : ");
		System.out.println("Num 1 : "+num1+" Num 2 : "+num2);
		s.close();
	}
}
