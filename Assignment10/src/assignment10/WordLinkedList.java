package assignment10;

import java.util.LinkedList;
import java.util.ListIterator;

/**
 * WordLinkedList is the implementation of the superclass WordList using the
 * Java build-in LinkedList
 * 
 * @author JMiller
 *
 */
public class WordLinkedList extends WordList {
	LinkedList<WordNode> list;

	/**
	 * Public constructor method WordLinkedList
	 */
	public WordLinkedList() {
		super();
		list = new LinkedList<>();
	}

	/**
	 * Protected method searchWord
	 * 
	 * @param inWord String
	 * @return -1 if inWord not found, index of word if it does
	 */
	private int searchWord(String inWord) {
		ListIterator<WordNode> wi = list.listIterator();
		int index = 0;

		while (wi.hasNext()) {
			WordNode node = wi.next();

			if (node.word.equals(inWord)) {
				return index;
			}
			index++;
		}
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
		if (index != -1) {
			return list.get(index).count;
		}
		return 0;
	}

	/**
	 * Public method existsWord
	 * 
	 * @param inWord String
	 * @return True if inWord exists in WordList, if does not exist return false
	 */
	@Override
	public boolean existsWord(String inWord) {
		int index = searchWord(inWord);
		if (index != -1) {
			return true;
		}
		return false;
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
			WordNode node = new WordNode(inWord, 1);
			list.add(node);
			incTotalAllWords();
			incNumUniqueWords();
			return 1;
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
		}

		WordNode node = list.get(index);
		node.count++;
		incTotalAllWords();
		return node.count;
	}

	/**
	 * Public method printWordList
	 * 
	 * @param inMinimum int
	 */
	@Override
	public void printWordList(int inMinimum) {
		System.out.println(super.toString());
		// Code to print linked list
		System.out.println("Total words " + list.size());
		ListIterator<WordNode> wi = list.listIterator();
		while (wi.hasNext()) {
			WordNode node = wi.next();

			if (node.count > inMinimum) {
				System.out.println(node.word + " : " + node.count);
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
