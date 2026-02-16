package DEBUG;

import java.io.File;
import java.util.Scanner;

public class PsalmsReaderMainDebug {

// Returns reference (example: Psalms 2:6)
	public static String getReference(String line) {

		int colon = line.indexOf(":");
		int spaceAfterVerse = line.indexOf(" ", colon);

		if (spaceAfterVerse == -1) {
			return line;
		}

		return line.substring(0, spaceAfterVerse);
	}

// Returns verse text only
	public static String getVerse(String line) {

		int colon = line.indexOf(":");
		int spaceAfterVerse = line.indexOf(" ", colon);

		if (spaceAfterVerse == -1) {
			return "";
		}

		return line.substring(spaceAfterVerse + 1);
	}

	public static void main(String[] args) {

		try {
			Scanner keyboard = new Scanner(System.in);

			System.out.print("What Book of Psalms chapter? ");
			int chapter = keyboard.nextInt();

			System.out.print("What Book of Psalms verse within the chapter? ");
			int verse = keyboard.nextInt();

			Scanner file = new Scanner(new File("bible-psalms.txt"));
			boolean found = false;

			while (file.hasNextLine()) {

				String line = file.nextLine();
				String reference = getReference(line);

				if (reference.equals("Psalms " + chapter + ":" + verse)) {
					System.out.println(getVerse(line));
					found = true;
					break;
				}
			}

			if (!found) {
				System.out.println("The chapter and verse does not exist.");
			}

			file.close();
			keyboard.close();

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}
}
