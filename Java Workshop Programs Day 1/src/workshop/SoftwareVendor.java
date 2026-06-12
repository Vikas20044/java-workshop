package workshop;
import java.util.Scanner;

public class SoftwareVendor {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter to Hours , Rate Per Hour and has External Consultants (Y/N) : ");
		double toHour = s.nextDouble();
		double ratePerHour=s.nextDouble();
		char hasExternalC = s.next();
		
		double hardwareInfraCosts=0.0;
	
		
		if(hasExternalC == 'y' || hasExternalC == 'Y') {
			System.out.println("Enter Consultant Hour and Consultant Rate Per Hour : ");
			double consHour = s.nextDouble();
			double rateHour = s.nextDouble();
			
		}
		System.out.println("Enter Has infrastructure : ");
		char hasInfra = s.next();
		
		if(hasInfra == 'y' || hasInfra == 'Y') {
			System.out.println("Enter infrastructure cost : ");
			hardwareInfraCosts = s.nextDouble();
	
			
		}
		
		System.out.println("Enter Has software licence: ");
		char hasSoftLic = s.next();
		
		if(hasSoftLic == 'y' || hasSoftLic == 'Y') {
			System.out.println("Enter software licence cost and frequency type : ");
			double softLicCost = s.nextDouble();
			double freqType = s.next();
	
			
		}
		double projectCost = toHour * ratePerHour;
		
		projectCost = projectCost+()
		
		
		s.close();
	}
	
	
}
