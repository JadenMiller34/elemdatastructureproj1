package PsalmsReaderOnce;

import java.io.File;
import java.util.Scanner;

/**
 * PsalmsReaderMain class allows the user to enter a single chapter and verse of
 * Psalms, then closes the program
 * 
 * @author JadenMiller34
 *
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
		try {
			String psalms;
			int chapter;
			int verse;
			boolean found = false;
//Establishes Scanner for user input with a try with resource to handle closing gracefully, then gathers input for chapter and verse
			try (Scanner userInput = new Scanner(System.in)) {
				System.out.println("What Book of Psalms chapter?");
				chapter = userInput.nextInt();
				System.out.println("What Book of Psalms verse within the chapter?");
				verse = userInput.nextInt();
			}
			// formats String psalms in order to search the file
			psalms = "Psalms " + chapter + ":" + verse;
			// Open the required text file for sequential read in a try with resource
			try (Scanner inputFile = new Scanner(new File("bible-psalms.txt"))) {
				// Check for EOF, read the next line, and display it
				while (inputFile.hasNextLine()) {
					String inLine, s;
					inLine = inputFile.nextLine();
					s = getVerse(inLine);

					// Checks if the reference is equal to the string we are searching for
					if (getReference(inLine).equals(psalms)) {
						System.out.println(s);
						found = true;
						break;
					} else {
						found = false;
					}
				}
			}
			if (found == false) {
				System.out.println("That chapter and verse was not found in the book of Psalms");
			}

// Close the required file when EOF is reached

		}
		// Catches file not found error
		catch (java.io.FileNotFoundException e) {
			System.out.println("ERROR: The file 'bible-psalms.txt' was not found. Please check the file location.");
		}
		// All other exceptions come here for graceful termination
		catch (Exception e) {
			System.out.println("PsalmsReaderMain Error: " + e);
		} // END try/catch
	} // END main

} // END class