package workshop;
import java.util.Scanner;
public class DoubleSeperation {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a double number : ");
		double num = s.nextDouble();
		int whole=(int)num;
		double fraction=num-whole;
		
		System.out.println("The whole number : "+whole+" Faction : "+fraction);
		
		
		
		s.close();
	}
}
