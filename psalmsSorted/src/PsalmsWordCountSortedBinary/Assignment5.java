package PsalmsWordCountSortedBinary;

import java.io.File;
import java.util.Scanner;

/**
 * PsalmsReaderMain class - Template for Assignment-5
 * 
 * @author Jmiller34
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

	static int addWordToSortedList(String inWord) {
		boolean foundWord = false;
		int left = 0;
		int right = lastIndex - 1;
		while (left <= right) {
			int middle = (left + right) / 2;

			// if inWord is after the middle word
			if (inWord.compareToIgnoreCase(words[middle]) > 0) {
				left = middle + 1;
				compareStringCount++;

			}
			// if inWord is before the middle word
			if (inWord.compareToIgnoreCase(words[middle]) < 0) {
				right = middle - 1;
				compareStringCount++;

			}
			// if inWord is the middle word
			if (inWord.compareToIgnoreCase(words[middle]) == 0) {
				count[middle]++;
				foundWord = true;
				compareStringCount++;
				break;
			}
		}
		// moves everything to the right of where the new word should go
		if (!foundWord) {
			for (int j = lastIndex - 1; j >= left; j--) {
				words[j + 1] = words[j];
				count[j + 1] = count[j];
				moveStringCount++;
			}
			// adds word if not in words array
			words[left] = inWord;
			count[left] = 1;
			lastIndex++;
			moveStringCount++;
		}
		return lastIndex;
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
			long milliTime = System.nanoTime() / 1000000;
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
			milliTime = System.nanoTime() / 1000000 - milliTime;
			System.out.println("Elapsed Time: " + (float) milliTime / 1000.0);
// Close the required file when EOF is reached
			inputFile.close();
			printWordList(1000);

		} // END try
		catch (Exception e) {
// All Exceptions come here for graceful termination
			System.out.println("PsalmsReaderMain Error: " + e);
		} // END catch
	} // END main

} // END class
