import java.lang.reflect.Array;

public class HashTable {
	int[] array = new int[1000];
	
	String values[];  // array to store string values
	boolean doubleHashing;  // whether or not to use double hashing
	
	public HashTable(int capacity) {
		this(capacity, false); // call the constructor below
	}
	
	public HashTable(int capacity, boolean doubleHashing) {
		values = new String[capacity];
		this.doubleHashing = doubleHashing;

	}
	
	/*
	 * The main goal of the hashFunction is to convert the key (in this case a string)
	 * to an integer that can be used to index into the array.
	 */
	public int hashFunction(String key) {
		/* This uses the hash function from the slides 
		 * "3 Hash Tables - Hash Functions.pdf"
		 * This function only works with lowercase letters.
		 */
		int hash = 0;
		for (int j =0; j < key.length(); j++)
        {
			int letter = key.charAt(j) - 96;
			hash = (hash * 27 + letter) % values.length;
		}
		return hash;
		// TODO write this method
	}
	public int hashFunction2(String key) {
		int hashVal = 0;
		for (int i = 0; i < key.length(); i++) {
			int letter = key.charAt(i) - 96;
			hashVal = (hashVal*27 + letter) % 7;
		}

		return 7 - hashVal;
	}
	
	
		
	public boolean insert(String key) {
		// this method returns true if the key was inserted in to the table
		// and false otherwise
		int index = hashFunction(key);
		//if (doubleHashing) {
			//index = hashFunction2(key);
		//}

		while (values[index] != null) {
			if (values[index].equals(key)) {
				return false;
			}
			if (doubleHashing) {
				index = hashFunction2(key);
			}
			if (!doubleHashing) {
				index++;
				//index %= values.length;
			}

		}
		values[index] = key;
		
		// TODO write this method
		return true;

	}
	

	public boolean contains(String key) {
		// this method returns true if the table contains the given key
		// and false otherwise
		int index = hashFunction(key);
		while (values[index] != null) {
			if (values[index].equals(key)) {
				return true;
			}
			if (doubleHashing) {
				index = hashFunction2(key);
			}
			if (!doubleHashing) {
				index++;
			}
		}
		// TODO write this method
		return false;
		
	}
	
	
	public void printAll() {
		
		for (int i = 0; i < values.length; i++) {
			System.out.println("values[" + i + "] = " + values[i]);
		}
		
	}
	
	
	@Override
	public String toString() {
		StringBuilder ret = new StringBuilder();
		
		for (int i = 0; i < values.length; i++) {
			ret.append("values[" + i + "] = " + values[i] + "\n");
		}
		
		return ret.toString();
	}
	
}
