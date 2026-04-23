package PsalmsWordCountSortedLinear;

import java.io.File;
import java.util.Scanner;

/**
 * PsalmsReaderMain class - Template for Assignment-5
 * 
 * @author JMiller34
 *
 */
public class Assignment5 {
	static String words[] = new String[15000];
	static int count[] = new int[15000];
	static int lastIndex = 0;
	static long compareStringCount = 0;
	static long moveStringCount = 0;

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
	 * addWordToSortedList - add word to sorted list or increment counter
	 * 
	 * @param inWord - the word to add to the list
	 * @return number of words in the list
	 */

	static void addWordToSortedList(String inWord) {
		boolean foundWord = false;

		for (int i = 0; i < lastIndex; i++) {
			compareStringCount++;

			// If statement checks to see if inWord comes before the current word index
			if (inWord.compareToIgnoreCase(words[i]) == 0) {
				count[i]++;
				foundWord = true;
				break;
			}
			// Checks to see if the input word and the current index are equal
			if (inWord.compareToIgnoreCase(words[i]) < 0) {
				for (int j = lastIndex; j > i; j--) {
					words[j] = words[j - 1];
					count[j] = count[j - 1];
					moveStringCount++;
				}
				words[i] = inWord;
				count[i] = 1;
				moveStringCount++;
				lastIndex++;
				foundWord = true;
				break;
			}
			// If statement checks if inWord comes after word index and if so keeps
			// searching
			if (inWord.compareToIgnoreCase(words[i]) > 0) {
				continue;
			}
		}
		// Adds the word if it is not currently in the array
		if (!foundWord) {
			words[lastIndex] = inWord;
			count[lastIndex] = 1;
			moveStringCount++;
			lastIndex++;
		}
	}

	/**
	 * printWordList - dump the list if count > inMinimum
	 */
	static void printWordList(int inMinimum) {
		System.out.println("Total words: " + lastIndex);
		System.out.println("Compare count: " + compareStringCount);
		System.out.println("Move count: " + moveStringCount);
		for (int i = 0; i < lastIndex; i++) {
			if (count[i] >= inMinimum) {
				System.out.println(words[i] + ":" + count[i]);
			}
		}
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
	 * PsalmsReaderMain main() - Template for Assignment-5
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		try {
// Open the required text file for sequential read
			Scanner inputFile = new Scanner(new File("bible-complete10.txt"));
// Check for EOF, read the next line, and display it
			while (inputFile.hasNextLine()) {
				String inLine, verse;
				String[] verseParsed;
				inLine = inputFile.nextLine();
				verse = getVerse(inLine);
				verseParsed = verse.split("[ :;,.'!?()-]+");
				for (String s : verseParsed) {
					addWordToSortedList(s.toLowerCase());
//addWordToSortedList(s.toLowerCase());
				}
			}
// Close the required file when EOF is reached
			inputFile.close();
			printWordList(100000);
		} // END try
		catch (Exception e) {
// All Exceptions come here for graceful termination
			System.out.println("PsalmsReaderMain Error: " + e);
		} // END catch
	} // END main

} // END class
