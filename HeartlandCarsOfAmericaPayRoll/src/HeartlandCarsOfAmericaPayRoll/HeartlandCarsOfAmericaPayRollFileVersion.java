package HeartlandCarsOfAmericaPayRoll;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Modified program for Heartland Cars of America
 */
public class HeartlandCarsOfAmericaPayRollFileVersion {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		// Creates reference variable of all three employee types
		fullTimeEmp fullTimeEmployee;
		partTimeEmp partTimeEmployee;
		SalesEmp salesEmployee;

		// Declare variables to input
		char inputEmployeeType;
		String inputFirstName;
		String inputLastName;
		double inputBaseSalary;
		double inputPayPerHour;
		int inputSalesVolume;
		int inputHoursWorked;

		// Get two input values
		Scanner scannedInfo = new Scanner(new File("C:\\payroll.dat.txt"));
		PrintWriter outFile = new PrintWriter(new FileWriter("C:\\payroll.dat"));

		while (scannedInfo.hasNext()) {
			inputEmployeeType = scannedInfo.next().charAt(0);
			switch (inputEmployeeType) {
			case 'F':
			case 'f':
				// get necessary values as input
				inputFirstName = scannedInfo.next();
				inputLastName = scannedInfo.next();
				inputBaseSalary = scannedInfo.nextDouble();
				inputHoursWorked = scannedInfo.nextInt();

				// creates an object and initialize data members
				fullTimeEmployee = new fullTimeEmp();
				fullTimeEmployee.setFirstName(inputFirstName);
				fullTimeEmployee.setLastName(inputLastName);
				fullTimeEmployee.setBaseSalary(inputBaseSalary);
				fullTimeEmployee.setHoursWorked(inputHoursWorked);

				// invoke the printPaystub method
				outFile.print(fullTimeEmployee.createPayStub());
				break;

			case 'P':
			case 'p':
				// get necessary values as input

				inputFirstName = scannedInfo.next();
				inputLastName = scannedInfo.next();
				inputPayPerHour = scannedInfo.nextDouble();
				inputHoursWorked = scannedInfo.nextInt();

				// create an object and initialize data members

				partTimeEmployee = new partTimeEmp();
				partTimeEmployee.setFirstName(inputFirstName);
				partTimeEmployee.setLastName(inputLastName);
				partTimeEmployee.setPayPerHour(inputPayPerHour);
				partTimeEmployee.setHoursWorked(inputHoursWorked);

				// invoke the printPayStub method
				outFile.print(partTimeEmployee.createsPayStub());
				break;
			case 's':
			case 'S':

				inputFirstName = scannedInfo.next();
				inputLastName = scannedInfo.next();
				inputBaseSalary = scannedInfo.nextDouble();
				inputSalesVolume = scannedInfo.nextInt();

				// create an object and initialize data members
				salesEmployee = new SalesEmp();
				salesEmployee.setFirstName(inputFirstName);
				salesEmployee.setLastName(inputLastName);
				salesEmployee.setBaseSalary(inputBaseSalary);
				salesEmployee.setSalesVolume(inputSalesVolume);

				// invoke the printPayStub method
				outFile.print(salesEmployee.createPayStub());
				break;

			}

		}
		outFile.close();
		scannedInfo.close();
	}

}
