import java.util.HashMap;
import java.util.Map;

public class FibonacciMethods {


	public static void compareFibonacciRuntimes() {
		
		int start = 0;
		int max = 40;
		int step = 5;
		
		System.out.printf("%20s, %20s, %20s, %20s%n", "n", "fib(n)", "run-time without memoizing(ms)", "run-time with memoizing (ms)");

		long startTime, endTime;
		double duration1, duration2;
		for (int i = start; i <= max; i += step) {
			startTime = System.nanoTime();
			long fib1i = fib1(i);
			endTime = System.nanoTime();
			duration1 = (endTime - startTime) / 1000000f; // divide by 1000000 to get milliseconds.

			startTime = System.nanoTime();
			long fib2i = fib2(i);
			endTime = System.nanoTime();
			duration2 = (endTime - startTime) / 1000000f;

			System.out.printf("%20d, %20d, %20f, %20f%n", i, fib1i, duration1, duration2);
			
		}
	}
	
	
	public static long fib1(int n) {
		if (n == 0 || n == 1) return 1;
		return fib1(n-1) + fib1(n-2);
	}
	
	
	public static Map<Integer, Long> fibTable = new HashMap<>();
	
	public static long fib2(int n) {
		// TODO Optimize this method using memoizing
		if (n == 0 || n == 1) return 1;
		if (fibTable.containsKey(n)) {
			return fibTable.get(n);
		}
		if (n > 1){
			fibTable.put(n, fib2(n-1) + fib2(n-2));
		}


		return fib2(n-1) + fib2(n-2);
	}
	
	public static void main(String[] args) {

		compareFibonacciRuntimes();
		
	}

}
