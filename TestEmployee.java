package in.kce.main;

import java.util.Scanner;

import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	//switch for menu
	System.out.println("Employee Management"
			+ "1. Store Employee\n"
			+ "2. Update Employee\n"
			+ "3. Fetch one Employee\n"
			+ "4. Fetch All Employee\n"
			+ "5. Delete Employee\n");
	int option=new Scanner(System.in).nextInt();
	switch (option) {
	case 1: {
		//Get 3 inputs
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.saveEmployee(option, null, null);
		if(result) {
			
		}
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + option);
	}
	
}
}
