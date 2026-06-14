package EmployeePack;
import java.util.Scanner;

import EmployeePack.empIDGenerator;
import EmployeePack.Employee;

import EmployeePack.PEmpPack.PEmp;
import EmployeePack.TEmpPack.TEmp;
import java.util.*;

public class Organization {
	static ArrayList<Employee> emp= new ArrayList<>();
	
	static Scanner sc = new Scanner(System.in);
	static int empCount=100;
	static Employee empRef = null;
	
	static void addEmployee() {
		
		if(empCount>0)
		{
			System.out.println("Enter the name , salary , designation");
			String name = sc.next();
			double sal = sc.nextDouble();
			String desig = sc.next(); 
			System.out.println();
			
			System.out.print("Enter Employee Type 1.Permanent 2. Templorary : ");
			int empType=sc.nextInt();
			
			if(empType==1) {
				System.out.println("Enter HRA : ");
				double hra = sc.nextDouble();
				empRef = new PEmp(empIDGenerator.getID(),name,sal,desig,hra);
				
			}
			else {
				System.out.println("Enter Duration : ");
				int duration = sc.nextInt();
				empRef = new TEmp(empIDGenerator.getID(),name,sal,desig,duration);
			}
			
			emp.add(empRef); 
			empCount--;
			
		}
		else System.out.println("No more employees can be added");
	}
	
	
	static void displEmployee() {
		if(empCount==0) System.out.println("Employee records are not yet available");
		else{
			
			System.out.println("1. Enter 1 to display ALl employee");
			System.out.println("2. Enter 2 to display Permanent employee");
			System.out.println("3. Enter 3 to display Temporary employee");
			int dispType = sc.nextInt();
			
			if(dispType==1) {
				for(Employee record: emp) {
					record.dispEmpDetails();
					System.out.println();
				}
			}
			else if(dispType==2) {
				for(Employee record: emp) {
					if(record instanceof PEmp) {
						record.dispEmpDetails();
						System.out.println();
					}
				}
			}
			else {
				for(Employee record: emp) {
					if(record instanceof TEmp) {
						record.dispEmpDetails();
						System.out.println();
					}
				}
			}
			
			
		}
	}
	static void searchEmployee() {
		if(empCount==0) System.out.println("Employee records are not yet available");
		else{
			
			System.out.println("1. Search by ID : ");
			System.out.println("2. Search by Designation : ");
			
			int searchType = sc.nextInt();
			
			if(searchType==1) {
				System.out.println("Enter Employee ID to search : ");
				int searchId = sc.nextInt();
				boolean found = false;
				for(Employee record: emp) {
					if(record.empID == searchId){
						record.dispEmpDetails();
						found=true;
					}
					
				}
				if(!found) System.out.println("Employee with ID "+searchId+" is not found. ");
			}
			else if(searchType==2) {
				System.out.println("Enter Employee Designation to search : ");
				String searchDesig = sc.next();
				boolean found = false;
				for(Employee record: emp) {
					if(record.empDesig.equalsIgnoreCase(searchDesig)){
						record.dispEmpDetails();
						found=true;
					}
					
				}
				if(!found) System.out.println("Employee with Designation "+searchDesig+" is not found. ");
			}
		}
			
	}

	
	public static void main(String[] args) {
			
		int choice;
		int cnt;
		do
		{
			System.out.println("1:AddEmp 2:DispEmp 3. Search Emp");
			System.out.print("Enter the choice : ");
			System.out.println();
			choice= sc.nextInt();
			switch(choice)
			{
			case 1: 
				addEmployee();
				break;
				
			case 2:
				displEmployee();
				break;
			case 3:
				searchEmployee();
				break;
				
			default:
				System.out.println("invalid choice");
				break;
				
			}
			System.out.println("Enter any key continue OR 0 to exit");
			cnt = sc.nextInt();
		}while(cnt!=0);
		sc.close();
		
	}

}

