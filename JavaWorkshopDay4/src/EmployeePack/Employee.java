package EmployeePack;


public class Employee 
{
	int empID;
	String empName;
	double empSal;
	String empDesig;
	static String orgName;
	static {
		orgName="XYZ";
	}
	
	
	public Employee(int empID,String empName, double empSal, String empDesig) {
			
		this.empID = empID;
		this.empName = empName;
		this.empSal = empSal;
		this.empDesig = empDesig;
	}


	public void dispEmpDetails()
	{
		System.out.println("Employee ID :"+empID);
		System.out.println("Employee  Name:"+empName);
		System.out.println("Employee Salary :"+empSal);
		System.out.println("Employee Organisation Name :"+orgName);
		System.out.println("Employee Designation :"+empDesig);
	}
	
	
}
