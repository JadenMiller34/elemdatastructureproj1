package HeartlandCarsOfAmericaPayRoll;

import java.util.Scanner;

/**
 * Heartland Cars of America pay roll
 */
public class HeartlandCarsOfAmericaPayRoll {

	public static void main(String[] args) {
		// Creates refference variable of all three employee types
		fullTimeEmp fullTimeEmployee;
		partTimeEmp partTimeEmployee;
		SalesEmp salesEmployee;

		// Declare variables to input

		char inputEmployeeType;
		String inputFirstName;
		String inputLastName;
		double inputPayPerHour;
		double inputBaseSalary;
		int inputSalesVolume;
		int inputHoursWorked;

		// Get two input values
		Scanner scannedInfo = new Scanner(System.in);
		System.out.print("Enter Employee Type : ");
		System.out.flush();
		inputEmployeeType = scannedInfo.next().charAt(0);
		System.out.println();

		switch (inputEmployeeType) {
		case 'F':
		case 'f':
			// get necessary values as input
			System.out.print("Enter First Name, " + "Last Name, Base Salary, Hours :  ");
			System.out.flush();
			inputFirstName = scannedInfo.next();
			inputLastName = scannedInfo.next();
			inputBaseSalary = scannedInfo.nextDouble();
			inputHoursWorked = scannedInfo.nextInt();
			System.out.println();

			// creates an object and initialize data members
			fullTimeEmployee = new fullTimeEmp();
			fullTimeEmployee.setFirstName(inputFirstName);
			fullTimeEmployee.setLastName(inputLastName);
			fullTimeEmployee.setBaseSalary(inputBaseSalary);
			fullTimeEmployee.setHoursWorked(inputHoursWorked);

			// invoke the printPayStub method
			System.out.print(fullTimeEmployee.createPayStub());

			break;

		case 'p':
		case 'P':
			// get necessary values as input
			System.out.print("Enter First Name, " + "Last Name, Pay per hour, Hours :  ");
			System.out.flush();

			inputFirstName = scannedInfo.next();
			inputLastName = scannedInfo.next();
			inputPayPerHour = scannedInfo.nextDouble();
			inputHoursWorked = scannedInfo.nextInt();
			System.out.println();

			// creates an object and initialize data members
			partTimeEmployee = new partTimeEmp();
			partTimeEmployee.setFirstName(inputFirstName);
			partTimeEmployee.setLastName(inputLastName);
			partTimeEmployee.setPayPerHour(inputPayPerHour);
			partTimeEmployee.setHoursWorked(inputHoursWorked);

			// invoke the printPayStub method
			System.out.print(partTimeEmployee.createsPayStub());

			break;
		case 'S':
		case 's':
			// get necessary values as input
			System.out.print("Enter First Name, Last Name, " + "Base Salary, Sales Volume : ");
			System.out.flush();

			inputFirstName = scannedInfo.next();
			inputLastName = scannedInfo.next();
			inputBaseSalary = scannedInfo.nextDouble();
			inputSalesVolume = scannedInfo.nextInt();
			System.out.println();

			// creates an object and initialize data members
			salesEmployee = new SalesEmp();
			salesEmployee.setFirstName(inputFirstName);
			salesEmployee.setLastName(inputLastName);
			salesEmployee.setBaseSalary(inputBaseSalary);
			salesEmployee.setSalesVolume(inputSalesVolume);
			System.out.print(salesEmployee.createPayStub());
		}
	}
}
