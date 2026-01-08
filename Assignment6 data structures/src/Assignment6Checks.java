
public class Assignment6Checks {

	public static void checkProblem1() {
		HashTable ht = new HashTable(10);
		
		System.out.println("Checking Problem 1...\n");
		
		System.out.print("---Calling insert 3 times...");
		ht.insert("one");
		ht.insert("two");
		ht.insert("three");
		
		
		String expected = "values[0] = null\n"
				+ "values[1] = null\n"
				+ "values[2] = null\n"
				+ "values[3] = null\n"
				+ "values[4] = null\n"
				+ "values[5] = null\n"
				+ "values[6] = two\n"
				+ "values[7] = three\n"
				+ "values[8] = one\n"
				+ "values[9] = null\n";

		if (!expected.equals(ht.toString())) {
			System.out.println(expected);
			System.out.println(ht.toString());
			System.out.println("\ninsert did not pass the checks...\n\n");
			return;
		}
		
		System.out.println(" Success!");
		
		
		System.out.print("---Calling insert and forcing a collision...");
		ht.insert("four");
		
		expected = "values[0] = null\n"
				+ "values[1] = null\n"
				+ "values[2] = null\n"
				+ "values[3] = null\n"
				+ "values[4] = null\n"
				+ "values[5] = null\n"
				+ "values[6] = two\n"
				+ "values[7] = three\n"
				+ "values[8] = one\n"
				+ "values[9] = four\n";
		
		if (!expected.equals(ht.toString())) {
			System.out.println("\ninsert did not pass the checks...\n\n");
			return;
		}
		
		System.out.println(" Success!");
		
		System.out.print("---Calling contains(four)...");
		
		if (!ht.contains("four")) {
			System.out.println("\ncontains did not pass the checks...\n\n");
			return;
		}
		
		System.out.println(" Success!");
		
		System.out.println("Checks passed for Problem 1!\n\n");
	}
	
	public static void checkProblem2() {
		HashTable ht = new HashTable(10, true);
		
		System.out.println("Checking Problem 2...\n");
		
		System.out.print("---Calling insert 3 times...");
		ht.insert("one");
		ht.insert("two");
		ht.insert("three");
		
		
		String expected = "values[0] = null\n"
				+ "values[1] = three\n"
				+ "values[2] = null\n"
				+ "values[3] = null\n"
				+ "values[4] = null\n"
				+ "values[5] = null\n"
				+ "values[6] = two\n"
				+ "values[7] = null\n"
				+ "values[8] = one\n"
				+ "values[9] = null\n";

		

		if (!expected.equals(ht.toString())) {
			System.out.println(expected);
			System.out.println(ht.toString());
			System.out.println("\ninsert did not pass the checks...\n\n");
			return;
		}
		
		System.out.println(" Success!");
		
		
		System.out.print("---Calling insert and forcing a collision...");
		ht.insert("four");
		
		expected = "values[0] = null\n"
				+ "values[1] = three\n"
				+ "values[2] = null\n"
				+ "values[3] = null\n"
				+ "values[4] = null\n"
				+ "values[5] = null\n"
				+ "values[6] = two\n"
				+ "values[7] = null\n"
				+ "values[8] = one\n"
				+ "values[9] = four\n";
		

		if (!expected.equals(ht.toString())) {
			System.out.println("\ninsert did not pass the checks...\n\n");
			return;
		}
		
		System.out.println(" Success!");
		
		System.out.print("---Calling contains(four)...");
		
		if (!ht.contains("four")) {
			System.out.println("\ncontains did not pass the checks...\n\n");
			return;
		}
		
		System.out.println(" Success!");
		
		System.out.println("Checks passed for Problem 2!\n\n");
	}
	
	public static void checkProblem3() {
		System.out.println("Checking Problem 3...\n");

		long startTime, endTime;
		
		startTime = System.nanoTime();
		long num = FibonacciMethods.fib2(40);
		
		endTime = System.nanoTime();
		
		float duration = (endTime - startTime) / 1000000f;
		
		if (num != 165580141) {
			System.out.println("Check did not pass...");
			System.out.println("The fibonacci number should be " + 165580141);
			return;
		}
		
		if (duration > 10) {
			System.out.println("Check did not pass...");
			System.out.println("Run-time was " + duration + "milliseconds");		
			System.out.println("Run-time should be < 10 milliseconds.");
			return;
		}
		
		
		System.out.println("Checks passed for Problem 3!");

	}
	
	public static void main(String[] args) {

		checkProblem1();
		//checkProblem2();
		checkProblem3();
		
	}

}
