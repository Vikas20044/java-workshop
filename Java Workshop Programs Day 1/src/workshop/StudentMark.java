package workshop;
import java.util.Scanner;
public class StudentMark {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.print("Enter the student name : ");
		String name = s.next();
		
		System.out.println("Enter marks in 3 subject : ");
		int m1=s.nextInt();
		int m2=s.nextInt();
		int m3=s.nextInt();
		System.out.println("The student marks summary : ");
		int total = m1+m2+m3;
		float avg = total/3;
		System.out.println("Name : "+name+" mark 1 : "+m1+" mark 2 : "+m2+" mark 3 : "+m3);
		System.out.println("Total : "+total+" Averae : "+avg);
		if(m1<35 || m2<35 || m3<35) System.out.println("Fail");
		else {
			if(avg>=65) System.out.println("First class");
			
			else if(avg>=50) System.out.println("Second class");
			
			else System.out.println("Fail");
		}
		
		s.close();
	}
}
