
package assignment10;

import java.util.HashMap;
import java.util.Iterator;

/**
 * WordHashMap is the implementation of the superclass WordList using the Java
 * build-in HashMap
 * 
 * @author JMiller
 *
 */
public class WordHashMap extends WordList {

	private HashMap<String, Integer> wordsHash;

	public WordHashMap() {
		super();
		wordsHash = new HashMap<String, Integer>();
	}

	/**
	 * Public method getWord
	 * 
	 * @param inWord String
	 * @return 0 if inWord not found, inWord count if found
	 */
	@Override
	public int getWord(String inWord) {
		if (wordsHash.containsKey(inWord) == true) {
			return wordsHash.get(inWord);
		} else {
			return 0;
		}
	}

	/**
	 * Public method existsWord
	 * 
	 * @param inWord String
	 * @return True if inWord exists in WordList, false if it does not
	 */
	@Override
	public boolean existsWord(String inWord) {
		if (wordsHash.containsKey(inWord)) {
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
		if (existsWord(inWord) == true) {
			return incWord(inWord);
		}
		wordsHash.put(inWord, 1);
		incTotalAllWords();
		incNumUniqueWords();
		return 1;
	}

	/**
	 * Public method incWord
	 * 
	 * @param inWord String
	 * @return 0 if inWord not found, incremented inWord count if found
	 */
	@Override
	public int incWord(String inWord) {
		if (wordsHash.containsKey(inWord) == true) {
			int count = wordsHash.get(inWord);
			count = count + 1;
			wordsHash.put(inWord, count);
			incTotalAllWords();
			return count;
		} else {
			return 0;
		}
	}

	/**
	 * Public method printWordList
	 * 
	 * @param inMinimum minimum word count threshold
	 */
	@Override
	public void printWordList(int inMinimum) {
		System.out.println(super.toString());

		if (wordsHash.size() > 0) {
			System.out.println("Total words: " + wordsHash.size());
			Iterator<String> wi = wordsHash.keySet().iterator();
			while (wi.hasNext()) {
				String key = wi.next();

				if (wordsHash.get(key) > inMinimum) {
					System.out.println(key + " : " + wordsHash.get(key));
				}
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
