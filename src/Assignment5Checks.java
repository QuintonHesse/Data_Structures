import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Assignment5Checks {

	public static String getOutputAsString(Runnable r) {
		// Create a stream to hold the output
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(baos);
		// IMPORTANT: Save the old System.out!
		PrintStream old = System.out;
		// Tell Java to use your special stream
		System.setOut(ps);
		// Print some output: goes to your special stream
		r.run();
		// Put things back
		System.out.flush();
		System.setOut(old);

		return baos.toString();
	}
	
	
	public static void checkProblem1() {

		BinarySearchTree bst = new BinarySearchTree();
		
		bst.insert(8, "A");
		bst.insert(4, "B");
		bst.insert(2, "B");
		bst.insert(1, "A");
		bst.insert(3, "C");
		bst.insert(6, "D");
		bst.insert(5, "E");
		bst.insert(7, "F");
		bst.insert(12, "F");
		bst.insert(10, "F");
		bst.insert(14, "A");
		bst.insert(9, "G");
		bst.insert(11, "G");
		bst.insert(13, "G");
		bst.insert(15, "G");
		
		int actual = bst.nodeCount();
		int expected = 15;
		
		if (actual != expected) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		System.out.println("Checks for nodeCount passed for Problem 1!");
		
		actual = bst.leafCount();
		expected = 8;
		
		if (actual != expected) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		System.out.println("Checks for leafCount passed for Problem 1!\n");
		System.out.println("Checks passed for Problem 1!");
		
	}
	
	public static void checkProblem2() {

		BinarySearchTree bst = new BinarySearchTree();
		
		bst.insert(8, "A");
		bst.insert(4, "B");
		bst.insert(2, "B");
		bst.insert(1, "A");
		bst.insert(3, "C");
		bst.insert(6, "D");
		bst.insert(5, "E");
		bst.insert(7, "F");
		bst.insert(12, "F");
		bst.insert(10, "F");
		bst.insert(14, "A");
		bst.insert(9, "G");
		bst.insert(11, "G");
		bst.insert(13, "G");
		bst.insert(15, "G");

		int actual = bst.height();
		int expected = 4;
		
		if (actual != expected) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		System.out.println("Checks passed for Problem 2!");
		
		
	}
	
	public static void checkProblem3() {

		BinarySearchTree bst = new BinarySearchTree();
		
		bst.insert(8, "A");
		bst.insert(4, "B");
		bst.insert(2, "B");
		bst.insert(1, "A");
		bst.insert(3, "C");
		bst.insert(6, "D");
		bst.insert(5, "E");
		bst.insert(7, "F");
		bst.insert(12, "F");
		bst.insert(10, "F");
		bst.insert(14, "A");
		bst.insert(9, "G");
		bst.insert(11, "G");
		bst.insert(13, "G");
		bst.insert(15, "G");
		
		String actual = getOutputAsString(() -> {
			bst.printLevel(0);
		});
		String expected = "8";
		
		if (!actual.trim().equals(expected)) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		actual = getOutputAsString(() -> {
			bst.printLevel(1);
		});
		expected = "4 12";
		
		if (!actual.trim().equals(expected)) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		
		actual = getOutputAsString(() -> {
			bst.printLevel(2);
		});
		expected = "2 6 10 14";
		
		if (!actual.trim().equals(expected)) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		actual = getOutputAsString(() -> {
			bst.printLevel(3);
		});
		expected = "1 3 5 7 9 11 13 15";
		
		if (!actual.trim().equals(expected)) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		actual = getOutputAsString(() -> {
			bst.printLevel(4);
		});
		expected = "";
		
		if (!actual.trim().equals(expected)) {
			System.out.println("Check did not pass...\n"
					+ "Expected: " + expected
					+ "\nActual: " + actual);
			return;
		}
		
		System.out.println("Checks passed for Problem 3!");
	}
	
	public static void main(String[] args) {
		checkProblem1();
		checkProblem2();
		checkProblem3();
	}

		
}
