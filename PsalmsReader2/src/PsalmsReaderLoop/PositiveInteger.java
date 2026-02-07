package PsalmsReaderLoop;

import java.util.Scanner;

/**
 * Sample code to be sure a positive number is input from the keyboard
 */
public class PositiveInteger {
	public static void main(String[] args) {
		int result = 0;
		boolean badNumber = true;
// Open up input from the user's keyboard
		Scanner in = new Scanner(System.in);
// We'll start the loop assuming any string input is bad
// (badNumber=true), and attempt to prove it's a positive integer
		do {
			System.out.print("Enter positive integer: ");
// Can the keyboard input be converted to an integer?
			if (in.hasNextInt()) {
// Here if the queued input string is an integer
				result = in.nextInt();
// Check to see if it is a positive integer (> 0)
				if (result > 0) {
					badNumber = false;
				} else {
					System.out.println("Error, not a positive integer");
					badNumber = true;
				}
			} else {
// Here if the queued input string is not an integer
				System.out.println("Error, not a positive integer");
				badNumber = true;
				in.next();
			}
// Post-test looping as long as Boolean badNumber is true
		} while (badNumber);
		System.out.println("Your valid result is " + result);
		System.out.println("Done, have a nice day!");
		in.close();
	} // END main
} // END class
