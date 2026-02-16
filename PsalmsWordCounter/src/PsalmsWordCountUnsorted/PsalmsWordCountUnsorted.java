package PsalmsWordCountUnsorted;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * PsalmsReaderMain class - Template for Assignment-4
 * 
 * @author JMiller
 * @version 1.0
 */
public class PsalmsWordCountUnsorted {
	static String words[] = new String[3000];
	static int count[] = new int[3000];
	static int lastIndex = 0;

	/**
	 * addWordToList - add word to list or increment counter
	 * 
	 * @param inWord - the word to add to the list
	 * @return number of words in the list
	 */

	static int addWordToList(String inWord) {
		boolean found = false;
		for (int i = 0; i < lastIndex; i++) {
			if (words[i] != null && words[i].equalsIgnoreCase(inWord)) {
				count[i] = count[i] + 1;
				found = true;
			}
		}
		if (found == false) {
			words[lastIndex] = inWord;
			count[lastIndex] = 1;
			lastIndex = lastIndex + 1;
		}
		return lastIndex;

	}

	/**
	 * printWordList - dump the list if count > inMinimum
	 */
	static void printWordList(int inMinimum) {
		for (int i = 0; i < lastIndex; i++)
			if (inMinimum < count[i]) {
				System.out.println(words[i] + " " + count[i]);
			}
		;
	}

	/**
	 * getVerse - Parse and return only the Psalms verse
	 * 
	 * @param inLine - the line to parse on tab delimiter
	 * @return right half of tab delimited string
	 */
	static String getVerse(String inLine) {
		String[] ver = inLine.split("\t");
		return ver[1];
	}

	/**
	 * PsalmsReaderMain main() - Template for Assignment-4
	 * 
	 * @param args
	 * @throws FileNotFoundException
	 */
	public static void main(String[] args) throws FileNotFoundException {
		try {
// Open the required text file for sequential read
			Scanner inputFile = new Scanner(new File("bible-psalms.txt"));
// Check for EOF, read the next line, and display it
			while (inputFile.hasNextLine()) {
				String inLine, verse;
				String[] verseParsed;
				inLine = inputFile.nextLine();
				verse = getVerse(inLine);
				verseParsed = verse.split("[ :;,.'!?()-]+");
				for (String s : verseParsed) {
					addWordToList(s.toLowerCase());
				}
			}
// Close the required file when EOF is reached
			inputFile.close();
			printWordList(1000);
		} // END try
		catch (Exception e) {
// All Exceptions come here for graceful termination
//			System.out.println("PsalmsReaderMain Error: " + e);
//		} // END catch
		}
	}
} // END main
// END class
