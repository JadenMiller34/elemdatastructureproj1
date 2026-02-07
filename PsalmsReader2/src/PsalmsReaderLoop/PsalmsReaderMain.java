package PsalmsReaderLoop;

import java.io.File;
import java.util.Scanner;

/**
 * PsalmsReaderMain class - Template for Assignment-3
 * 
 * @author TMyatt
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
			Boolean found = false;
			Scanner userInput = new Scanner(System.in);
			System.out.println("What chapter of Psalms");
			chapter = userInput.nextInt();
			System.out.println("What verse of the chapter");
			verse = userInput.nextInt();
			psalms = "Psalms " + chapter + ":" + verse;
// Open the required text file for sequential read
			Scanner inputFile = new Scanner(new File("bible-psalms.txt"));
// Check for EOF, read the next line, and display it

			while (inputFile.hasNextLine()) {
				String inLine, s;
				inLine = inputFile.nextLine();
				s = getVerse(inLine);
				if (getReference(inLine).equals(psalms)) {
					System.out.println(s);
					found = true;
					break;
				} else {
					found = false;
				}
			}
			if (found == false) {
				System.out.println("That chapter and verse was not found in the book of Psalms");
			}

// Close the required file when EOF is reached
			inputFile.close();
			userInput.close();
		} catch (Exception e) {
// All Exceptions come here for graceful termination
			System.out.println("PsalmsReaderMain Error: " + e);
		} // END try/catch
	} // END main

} // END class