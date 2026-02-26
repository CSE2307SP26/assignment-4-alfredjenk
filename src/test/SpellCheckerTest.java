package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	public void wordCountZero() { //implement word count test
		//1. Construct Objects
		SpellChecker checker = new SpellChecker();

		//2. Call the methjod being tested
		int words = checker.getNumberOfWords();

		//3. Use assertions to verify results
		assertEquals(0, words);
	}

	@Test
	public void wordCount() { //check counter

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();
		
		//2. add words
		
		checker.addWord("This");

		//3. Call the methjod being tested

		int words = checker.getNumberOfWords();

		//4. Get new word count that should be 1
		
		assertEquals(1, words);

	}

	@Test
	public void testDupe() {

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();
		
		//2. add dupe words
		
		checker.addWord("This");
		checker.addWord("This");


		//3. Call the methjod being tested

		int words = checker.getNumberOfWords();

		//4. Get new word count that should be 1
		
		assertEquals(1, words);

	}

	@Test
	public void properlySpelled() {

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();
		
		//2. assert a correctly spelled word"		

		assertEquals(0, checker.spelledCorrect("This"));


	}

	@Test
	public void wronglySpelled() {

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();
		
		//2. assert an incorrectly spelled word"		

		assertEquals(1, checker.spelledCorrect("Hhis"));
		

	}

	@Test
	public void capsIgnore() {


		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();
		
		//2. assert a correctly spelled word"		

		assertEquals(0, checker.spelledCorrect("CaT"));
		assertEquals(0, checker.spelledCorrect("THIs"));

	}

	@Test
	public void suggestTest() {

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();

		//2. check word with suggested word

		assertEquals("This", checker.suggestWord("Hhis")); //suggestWord(), returns suggested str word
		


	}

	@Test
	public void suggestTestDupe() {


		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();

		//2. check word with suggested word correctly spelled

		assertEquals("This", checker.suggestWord("This"));


	}

	@Test
	public void getNumberCorrect() { //get the number of correct words

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();
		
		//2. add (in)correct words
		
		checker.addWord("This");
		checker.addWord("Cat");
		checker.addWord("That");
		checker.addWord("Hhis");
		checker.addWord("Bakc");

		//4. Get new word count that should be 1
		
		assertEquals(3, checker.getCorrect());

	}


	@Test
	public void suggestSeperate() { //check for suggest of "Cat" if spelled "Ca t"

		//1. Construct Objects
		
		SpellChecker checker = new SpellChecker();


		//check for correct word in dict

		assertEquals("Cat", checker.suggestWords("Ca t"));

	}

}
