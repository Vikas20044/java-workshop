package Version1;

class empIDGenerator{
	static int empID;
	static {
		empID=0;
	}
	static int getEmpID() {
		return ++empID;
	}
	
	
}

public class Employee{
	String empName,empDesignation;
	static String orgName;
	double empSalary;
	int empID;
	Employee(String empName, String empDesignation,Double empSalary){
		this.empID = empIDGenerator.getEmpID();
		this.empName=empName;
		this.empDesignation=empDesignation;
		this.empSalary=empSalary;
	}
	void display() {
		System.out.println("Employee Name : "+empName);
		System.out.println("Employee Id"+empID);
		System.out.println("Employee Designation"+empDesignation);
		System.out.println("Employee Salary"+empSalary);
	
	}
	
}
public class EmployeeMain {
	public static void main(String[] args) {
		Employee []emp = new Employee[100];
	}
}
