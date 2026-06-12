package EmployeePack.TEmpPack;
import EmployeePack.Employee;


public class TEmp extends Employee {
	int empID;
	String empName;
	double empSal;
	String empDesig;
	int duration;
	public TEmp(int empID,String empName, double empSal, String empDesig,int duration){
		super(empID,empName,empSal,empDesig);
		this.duration=duration;
		
	}
	@Override
	public void dispEmpDetails() {
		super.dispEmpDetails();
		System.out.println(" Duration : "+duration);
	}


}
