package assignment10;

/**
 * WordNode is a class that holds the constructors for the WordNodes that make
 * the linked list
 *
 * @author JMiller34
 */
public class WordNode {
	String word;
	int count;
	WordNode next;

	public WordNode() {
		this.word = null;
		this.count = 1;
		this.next = null;
	}

	public WordNode(String inWord) {
		this.word = inWord;
		this.count = 1;
		this.next = null;
	}

	public WordNode(String inWord, int inCount) {
		this.word = inWord;
		this.count = inCount;
		this.next = null;
	}
}
