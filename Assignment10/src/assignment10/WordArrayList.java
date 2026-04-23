package assignment10;

import java.util.ArrayList;
import java.util.ListIterator;

/**
 * WordArrayList is the implementation of the superclass WordList using the Java
 * build-in ArrayList ADT.
 * 
 * @author JMiller34
 *
 */
public class WordArrayList extends WordList {
	/** private data - stores word strings */
	static ArrayList<String> words;
	/** private data - stores count of word occurrences */
	static ArrayList<Integer> count;

	/**
	 * Public constructor method WordArrayList
	 */
	public WordArrayList() {
		super();
		words = new ArrayList<String>();
		count = new ArrayList<Integer>();
	}

	// tracks position needed for insertion
	private static int low = 0;

	/**
	 * Protected method searchWord
	 * 
	 * @param inWord String
	 * @return -1 if inWord not found, array index if found
	 */
	private int searchWord(String inWord) {
		int left = 0;
		int right = words.size() - 1;

		while (left <= right) {
			int middle = (left + right) / 2;
			int compare = inWord.compareToIgnoreCase(words.get(middle));
			if (compare > 0) {
				left = middle + 1;
				low = left;

			} else if (compare < 0) {
				right = middle - 1;
			} else {
				low = left;
				return middle;
			}
		}
		low = left;
		return -1;
	}

	/**
	 * Public method getWord
	 * 
	 * @param inWord String
	 * @return 0 if inWord not found, inWord count if found
	 */
	@Override
	public int getWord(String inWord) {
		int index = searchWord(inWord);
		if (index == -1) {
			return 0;
		} else {
			return count.get(index);
		}
	}

	/**
	 * Public method existsWord
	 * 
	 * @param inWord String
	 * @return True if inWord exists in WordList
	 */
	@Override
	public boolean existsWord(String inWord) {
		if (searchWord(inWord) != -1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Public method addWord
	 * 
	 * @param inWord String
	 * @return 1 if inWord not found, incremented inWord count if found
	 */
	@Override
	public int addWord(String inWord) {
		if (searchWord(inWord) == -1) {
			if (low != -1) {
				words.add(low, inWord);
				count.add(low, 1);
				incTotalAllWords();
				incNumUniqueWords();
				return 1;
			}
		}

		return incWord(inWord);

	}

	/**
	 * Public method incWord
	 * 
	 * @param inWord String
	 * @return 0 if inWord not found, incremented inWord count if found
	 */
	@Override
	public int incWord(String inWord) {
		int index = searchWord(inWord);
		if (index == -1) {
			return 0;
		} else {
			count.set(index, count.get(index) + 1);
			incTotalAllWords();
			return count.get(index);
		}
	}

	/**
	 * Public method printWordList
	 * 
	 * @param inMinimum
	 */
	@Override
	public void printWordList(int inMinimum) {
		System.out.println(super.toString());
		ListIterator<String> wi = words.listIterator();
		ListIterator<Integer> ci = count.listIterator();
		while (wi.hasNext() && ci.hasNext()) {
			String w = wi.next();
			int c = ci.next();
			if (c >= inMinimum) {
				System.out.println(w + ":" + c);
			}
		}
	}

	/**
	 * Public string method toString
	 * 
	 * @return A string with Unique Words and Total Word Count
	 */
	@Override
	public String toString() {
		return super.toString();
	}

}
