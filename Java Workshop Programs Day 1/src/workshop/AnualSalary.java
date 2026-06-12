package workshop;
import java.util.Scanner;
public class AnualSalary {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter employee Name and empID: ");
		String name= s.next();
		String empID = s.next();
		System.out.println("Enter employee basic, special allowance , bous percentage, monthly tax  : ");
		double basic= s.nextDouble();
		double spAllowance = s.nextDouble();
		double percBonus = s.nextDouble();
		double taxSav = s.nextDouble();
	
		
		double monthlyGross = basic+spAllowance;
		double bonus = ((basic*12)*(percBonus))/100.00;
		double grossAnnual = monthlyGross*12 + bonus;
		
		double antaxSav=taxSav*12,netAnnual,taxPaid=0.0,taxableIncome;
		
		if(grossAnnual>100000) {
			if(taxSav<100000) taxableIncome = grossAnnual - antaxSav;

			else taxableIncome = grossAnnual - 100000;
			
			if(taxableIncome > 250000) taxPaid = 25000+(taxableIncome-250000)*0.3;
			
			else if(taxableIncome > 150000) taxPaid = 5000+(taxableIncome-150000)*0.2;
			
			else if(taxableIncome > 100000) taxPaid = (taxableIncome-100000)*0.1;
		}
		
		netAnnual = grossAnnual - taxPaid;
		
		System.out.println("Annual Gross : "+grossAnnual);
		
		System.out.println("Net Annual Income : "+netAnnual);
		
		System.out.println("Tax paid : "+taxPaid);

		
		s.close();
	}
}
