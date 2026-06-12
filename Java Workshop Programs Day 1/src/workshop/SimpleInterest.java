package workshop;
import java.util.Scanner;
public class SimpleInterest {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		double principle,interestRate,time,simpleInterest;
		System.out.print("Enter principle amount : ");
		principle = s.nextDouble();
		System.out.print("Enter rate of interest : ");
		interestRate=s.nextDouble();
		System.out.print("Enter the time :");
		time=s.nextDouble();
		
		simpleInterest=(principle* interestRate * time)/100;
		
		System.out.println("The simple interest : "+simpleInterest);
		s.close();
;	}
}
