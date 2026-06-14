package EmployeePack;

import java.util.Scanner;
import EmployeePack.empIDGenerator;
import EmployeePack.Employee;
import EmployeePack.PEmpPack.PEmp;
import EmployeePack.TEmpPack.TEmp;
import java.util.*;

class InvalidChoiceException extends Exception {
	String msg;
	InvalidChoiceException(String m) {
		msg = m;
	}
	public String toString() {
		return msg;
	}
}

class UserThread extends Thread {
	Thread mt;
	UserThread(String name, Thread m) {
		mt = m;
		setName(name);
		start();
	}
	public void run() {
		try {
			Organization2.addEmployee();
			synchronized (mt) {
				mt.notify();
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}

public class Organization3 {
	static TreeMap<String, ArrayList<Employee>> treeMap = new TreeMap<String, ArrayList<Employee>>();
	static Scanner sc = new Scanner(System.in);
	static int empCount = 100;
	static Employee empRef = null;
	
	static void addEmployee() {
		if (empCount > 0) {
			System.out.print("Enter Employee Type 1.Permanent 2. Temporary : ");
			int ch = sc.nextInt();
			try {
				if (ch < 1 || ch > 2) {
					throw new InvalidChoiceException("Invalid choice in selecting employee ! ");
				} else {
					System.out.println("Enter the name , salary , designation");
					String name = sc.next();
					double sal = sc.nextDouble();
					String desig = sc.next(); 
					System.out.println();
					if (ch == 1) {
						String empType = "Permanent";
						System.out.println("Enter HRA : ");
						double hra = sc.nextDouble();
						
						if (treeMap.containsKey(empType)) {
							ArrayList<Employee> emp = treeMap.get(empType);
							emp.add(new PEmp(empIDGenerator.getID(), name, sal, desig, hra));
						} else {
							ArrayList<Employee> emp = new ArrayList<>();
							emp.add(new PEmp(empIDGenerator.getID(), name, sal, desig, hra));
							treeMap.put(empType, emp);
						}
					}
					if (ch == 2) {
						String empType = "Temporary";
						System.out.println("Enter Duration : ");
						int duration = sc.nextInt();
						
						if (treeMap.containsKey(empType)) {
							ArrayList<Employee> emp = treeMap.get(empType);
							emp.add(new TEmp(empIDGenerator.getID(), name, sal, desig, duration));
						} else {
							ArrayList<Employee> emp = new ArrayList<>();
							emp.add(new TEmp(empIDGenerator.getID(), name, sal, desig, duration));
							treeMap.put(empType, emp);
						}
					}
					empCount--;
				}
			} catch (InvalidChoiceException s1) {
				System.out.println(s1);
				addEmployee();
			}
		} else {
			System.out.println("No more employees can be added");
		}
	}
	
	static void displEmployee() {
		if (empCount == 100) {
			System.out.println("Employee records are not yet available");
		} else {
			System.out.println("1. Enter 1 to display All employee");
			System.out.println("2. Enter 2 to display Permanent employee");
			System.out.println("3. Enter 3 to display Temporary employee");
			int dispType = sc.nextInt();
			try {
				if (dispType < 1 || dispType > 3) {
					throw new InvalidChoiceException("Invalid choice in selecting display type !");
				} else {
					if (dispType == 1) {
						Set<String> keys = treeMap.keySet();
						Iterator<String> iter = keys.iterator();
						System.out.println("All Employees Details : ");
						while (iter.hasNext()) {
							String empType = iter.next();
							System.out.println(empType);
							ArrayList<Employee> emp = treeMap.get(empType);
							for (Employee record : emp) {
								record.dispEmpDetails();
								System.out.println();
							}
						}
					} else if (dispType == 2) {
						boolean tEmpCount = false;
						Set<String> keys = treeMap.keySet();
						Iterator<String> iter = keys.iterator();
						System.out.println("Permanent Employees : ");
						while (iter.hasNext()) {
							String empType = iter.next();				
							ArrayList<Employee> emp = treeMap.get(empType);
							for (Employee record : emp) {
								if (record instanceof PEmp) record.dispEmpDetails();
								tEmpCount = true;
								System.out.println();
							}
						} 
						if (!tEmpCount) System.out.println("Permanent employee not available.");
					} else {
						boolean pEmpCount = false;
						Set<String> keys = treeMap.keySet();
						Iterator<String> iter = keys.iterator();
						System.out.println("Temporary Employees : ");
						while (iter.hasNext()) {
							String empType = iter.next();
							ArrayList<Employee> emp = treeMap.get(empType);
							for (Employee record : emp) {
								if (record instanceof TEmp) {
									record.dispEmpDetails();
									pEmpCount = true;
								}
								System.out.println();
							}
						}
						if (!pEmpCount) System.out.println("Temporary employee not available.");
					}
				}
			} catch (InvalidChoiceException m) {
				System.out.println(m);
				displEmployee();
			}
		}
	}

	static void searchEmployee() {
		if (empCount == 100) {
			System.out.println("Employee records are not yet available");
		} else {
			System.out.println("1. Search by ID : ");
			System.out.println("2. Search by Designation : ");
			int searchType = sc.nextInt();
			try {
				if (searchType < 1 || searchType > 2) throw new InvalidChoiceException("Invalid choice in selecting search type");
				else {
					if (searchType == 1) {
						System.out.println("Enter Employee ID to search : ");
						int searchId = sc.nextInt();
						boolean found = false;
						Set<String> keys = treeMap.keySet();
						Iterator<String> iter = keys.iterator();
					
						while (iter.hasNext()) {
							String empType = iter.next();
							ArrayList<Employee> emp = treeMap.get(empType);
							for (Employee record : emp) {
								if (record.empID == searchId) {
									record.dispEmpDetails();
									found = true;
									break;
								}
								System.out.println();
							}
						}
						if (!found) System.out.println("Employee with ID " + searchId + " is not found. ");
					} else if (searchType == 2) {
						System.out.println("Enter Employee Designation to search : ");
						String searchDesig = sc.next();
						boolean found = false;
						Set<String> keys = treeMap.keySet();
						Iterator<String> iter = keys.iterator();
						
						while (iter.hasNext()) {
							String empType = iter.next();
							ArrayList<Employee> emp = treeMap.get(empType);
							for (Employee record : emp) {
								if (record.empDesig.equalsIgnoreCase(searchDesig)) {
									record.dispEmpDetails();
									found = true;
									break;
								}
								System.out.println();
							}
						}
						if (!found) System.out.println("Employee with ID " + searchDesig + " is not found. ");
					}
				}
			} catch (InvalidChoiceException m) {
				System.out.println(m);
			}
		}
	}
	
	public static void main(String[] args) {
		Thread mainThreadRef = Thread.currentThread();
		mainThreadRef.setName("MainThread");	
		int choice;
		int cnt;
		do
		{
			System.out.println("1:AddEmp 2:DispEmp 3. Search Emp");
			System.out.println("Enter the choice : ");
			System.out.println();
			choice = sc.nextInt();
			try
			{
				if (choice < 1 || choice > 3) {
					throw new InvalidChoiceException("Invalid choice");
				}	
				else {
					switch (choice) {
					case 1: 
						synchronized (mainThreadRef) {
							new UserThread("ChildThread", mainThreadRef);
							try {
								mainThreadRef.wait();
							} catch (InterruptedException e) {
								System.out.println(e);
							}
						}
						break;
						
					case 2:
						displEmployee();
						break;
						
					case 3:
						searchEmployee();
						break;
					}
				}
			} catch (InvalidChoiceException s1) {
				System.out.println(s1);
			}
			
			System.out.println("Enter any 1 continue OR 0 to exit");
			cnt = sc.nextInt();
			try {
				if (cnt != 0 && cnt != 1) throw new InvalidChoiceException("Invalid choice in application continue or exit.");
			} catch (InvalidChoiceException m) {
				System.out.println(m);
			}
			
		} while (cnt != 0);			
		sc.close();	
	}
}