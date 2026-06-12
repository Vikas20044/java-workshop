package workshop;
import java.util.Scanner;

public class DisplayNumber {
	public static String getWord(int n) {
		if(n==1) return "One";
		else if(n==2) return "Two";
		else if(n==3) return "Three";
		else if(n==4) return "Four";
		else if(n==5) return "Five";
		else if(n==6) return "Six";
		else if(n==7) return "Seven";
		else if(n==8) return "Eigth";
		else if(n==9) return "Nine";
		else return "Zero";
	}
	public static void main(String[] args) {
	
		String res="";
		String word;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		while(num>0) {
			word=getWord(num%10)+" "+res;
			res=word;
			num/=10;
		}
		System.out.println("The numbers in word : "+res);
		s.close();
		
		
	}
}
