package PsalmsReaderLoop;

import java.io.File;
import java.util.Scanner;

/**
 * PsalmsReaderMain allows users to pick a chapter and verse from the book of
 * Psalms and have it printed to the output It then loops through and allows the
 * user to continue inputting chapters and verses while verifying the inputs for
 * both are positive integers Upon 0 being entered for the chapter, the program
 * terminates
 * 
 * @author JadenMiller34
 */
public class PsalmsReaderMain {

	/**
	 * getReference - Parse and return only the Psalms reference
	 * 
	 * @param inLine
	 * @return left half of tab delimited string
	 */
	static String getReference(String inLine) {
		String[] ref = inLine.split("\t");
		return ref[0];
	}

	/**
	 * getVerse - Parse and return only the Psalms verse
	 * 
	 * @param inLine
	 * @return right half of tab delimited string
	 */
	static String getVerse(String inLine) {
		String[] ver = inLine.split("\t");
		return ver[1];
	}

	/**
	 * PsalmsReaderMain main() - Template for Assignment-3
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		// Creates a scanner object in order to gather user input within a try with
		// resource
		try (Scanner userInput = new Scanner(System.in)) {

			// Allows for program to search for a chapter of Psalms and validates that it is
			// a positive non zero integer
			while (true) {
				int chapter = 0;
				boolean badNumber;
				do {
					badNumber = false;
					System.out.println("What Book of Psalms chapter?");
					// keeps running as long as the user is still inputting integers
					if (userInput.hasNextInt()) {
						chapter = userInput.nextInt();

						// Allows program to exit upon entering a zero
						if (chapter == 0) {
							System.out.println("Thanks for reading the book of Psalms!");
							System.exit(0);
						}
						// validates that the chapter is a positive integer
						if (chapter < 0) {
							System.out.println("ERROR: Chapter must be a positive integer, please enter another verse");
							badNumber = true;
						}

					} else {

						badNumber = true;
						userInput.next(); // removes input if it is not positive
					}
				} while (badNumber);
				//
				int verse = 0;
				boolean badNumberV;
				do {
					badNumberV = false;
					System.out.println("What Book of Psalms verse within the chapter?");
					if (userInput.hasNextInt()) {
						verse = userInput.nextInt();
						if (verse <= 0) {
							System.out.println("ERROR: Verse must be a positive non zero integer, start again");
							badNumberV = true;
						}

					} else {
						System.out.println("ERROR: Verse must be a positive integer, enter a positive integer.");
						badNumberV = true;
						userInput.next(); // removes input if it is not positive
					}

				} while (badNumberV);

				try {
					String psalms;
					psalms = "Psalms " + chapter + ":" + verse;
					// Open the required text file for sequential read
					try (Scanner inputFile = new Scanner(new File("bible-psalms.txt"))) {
						boolean found = false;
						// Check for EOF, read the next line, and display it
						while (inputFile.hasNextLine()) {
							String inLine, s;
							inLine = inputFile.nextLine();
							s = getVerse(inLine);
							if (getReference(inLine).equals(psalms)) {
								System.out.println(s);
								found = true;
								break;
							}
						}
						if (found == false) {
							System.out.println("ERROR: The chapter and verse does not exist, start again.");
						}
					}

				}
				// Error message specifically for missing file
				catch (java.io.FileNotFoundException e) {
					System.out.println(
							"ERROR: The file 'bible-psalms.txt' was not found. Please check the file location.");
				}

				// All Exceptions come here for graceful termination
				catch (Exception e) {
					System.out.println("PsalmsReaderMain Error: " + e);
				}
			} // end while
		} // end try-with-resources
	} // end main
} // end class