package EmployeePack.PEmpPack;
import EmployeePack.Employee;

public class PEmp extends Employee{
	int empID;
	String empName;
	double empSal;
	String empDesig;
	double hra;
	public PEmp(int empID,String empName, double empSal, String empDesig, double hra){
		super(empID,empName,empSal,empDesig);	
		this.hra=hra;
	}
	
	@Override
	public void dispEmpDetails() {
		super.dispEmpDetails();
		System.out.println(" HRA : "+hra);
	}
	
}
