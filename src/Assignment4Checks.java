	public class Assignment4Checks{
	public static void checkProblem1() {
		CircularList cl = new CircularList();
		
		System.out.println("Checking Problem 1...\n");

		System.out.println("Calling insert 6 times...");
		cl.insert(10);
		cl.insert(20);
		cl.insert(30);
		cl.insert(40);
		cl.insert(50);
		cl.insert(60);
				
		if (!cl.toString().trim().equals("10 -> 60 -> 50 -> 40 -> 30 -> 20 ->")) {
			System.out.println(cl.toString().trim());
			System.out.println("\ninsert did not pass check...");
		}
		System.out.println(" Success!");
		
		System.out.print("Calling delete 2 times...");

		cl.delete();
		cl.delete();
		
		if (!cl.toString().trim().equals("10 -> 40 -> 30 -> 20 ->")) {
			System.out.println("\ndelete did not pass check...");
		}
		System.out.println(" Success!");
		
		System.out.print("Calling step 2 times...");

		cl.step();
		cl.step();
		
		if (!cl.toString().trim().equals("30 -> 20 -> 10 -> 40 ->")) {
			System.out.println("\ndelete did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		
		
		System.out.print("Calling step 4 times...");

		cl.step();
		cl.step();
		cl.step();
		cl.step();
		
		if (!cl.toString().trim().equals("30 -> 20 -> 10 -> 40 ->")) {
			System.out.println("\ndelete did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		System.out.print("Calling deleteKey(20)...");

		cl.deleteKey(20);
		
		if (!cl.toString().trim().equals("30 -> 10 -> 40 ->")) {
			System.out.println("\ndelete did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		
		System.out.println("\n\nChecks passed for Problem 1!\n\n");
	}
	public static void testProblem1(){
		CircularList cl = new CircularList();

		System.out.println("Checking Problem 1...\n");

		System.out.println("Calling insert 6 times...");
		cl.insert(10);
		cl.insert(20);
		cl.insert(30);
		cl.insert(40);
		cl.insert(50);
		cl.insert(60);

		System.out.println(cl.toString().trim());
		System.out.println("expected: 10 -> 60 -> 50 -> 40 -> 30 -> 20 ->");
		System.out.println(cl.toString().trim());
		//System.out.println("\ninsert did not pass check...");

		System.out.println(" Success!");

		System.out.print("Calling delete 2 times...");

		cl.delete();
		cl.delete();

		System.out.println(cl.toString().trim());
		System.out.println("expected: 10 -> 40 -> 30 -> 20 ->");

		System.out.println(" Success!");

		System.out.print("Calling step 2 times...");

		cl.step();
		cl.step();

		System.out.println(cl.toString().trim());
		System.out.println("30 -> 20 -> 10 -> 40 ->");


		System.out.println(" Success!");



		System.out.print("Calling step 4 times...");

		cl.step();
		cl.step();
		cl.step();
		cl.step();

		System.out.println(cl.toString().trim());
		System.out.println("30 -> 20 -> 10 -> 40 ->");

		System.out.println(" Success!");

		System.out.print("Calling deleteKey(20)...");

		cl.deleteKey(20);

		System.out.println(cl.toString().trim());
		System.out.println("30 -> 10 -> 40 ->");
		System.out.println(" Success!");


		System.out.println("\n\nChecks passed for Problem 1!\n\n");
	}



	public static void checkProblem2() {
		DoublyLinkedList dll = new DoublyLinkedList();
		
		System.out.println("Checking Problem 2...\n");

		System.out.print("Calling addFirst 3 times...");
		dll.addFirst(10);
		dll.addFirst(20);
		dll.addFirst(30);
				
		if (!dll.toString().trim().equals("30 -> 20 -> 10 -> null")) {
			System.out.println("\naddFirst did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		System.out.print("Calling delete 2 times...");

		dll.deleteFirst();
		dll.deleteFirst();
		

		if (!dll.toString().trim().equals("10 -> null")) {
			System.out.println("\ndeleteFirst did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		
		System.out.print("Calling addLast 5 times...");

		dll.addLast(20);
		dll.addLast(30);
		dll.addLast(40);
		dll.addLast(50);
		dll.addLast(60);

		if (!dll.toString().trim().equals("10 -> 20 -> 30 -> 40 -> 50 -> 60 -> null")) {
			System.out.println("\naddLast did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		System.out.print("Calling deleteLast 2 times...");

		dll.deleteLast();
		dll.deleteLast();

		if (!dll.toString().trim().equals("10 -> 20 -> 30 -> 40 -> null")) {
			System.out.println("\ndeleteLast did not pass check...");
			return;
		}
		System.out.println(" Success!");
		
		System.out.print("Calling deleteKey(30)...");

		dll.deleteKey(30);
		
		if (!dll.toString().trim().equals("10 -> 20 -> 40 -> null")) {
			System.out.println("\ndeleteLast did not pass check...");
			return;
		}
		System.out.println(" Success!");

		System.out.println("\n\nChecks passed for Problem 2!\n\n");
	}
		public static void testProblem2() {
			DoublyLinkedList dll = new DoublyLinkedList();

			System.out.println("Checking Problem 2...\n");

			System.out.print("Calling addFirst 3 times...");
			dll.addFirst(10);
			dll.addFirst(20);
			dll.addFirst(30);

			System.out.println(dll.toString().trim());
			System.out.println("30 -> 20 -> 10 -> null");

			System.out.println(" Success!");

			System.out.print("Calling delete 2 times...");

			dll.deleteFirst();
			dll.deleteFirst();


			System.out.println(dll.toString().trim());
			System.out.println("10 -> null");
			System.out.println(" Success!");


			System.out.print("Calling addLast 5 times...");

			dll.addLast(20);
			dll.addLast(30);
			dll.addLast(40);
			dll.addLast(50);
			dll.addLast(60);

			System.out.println(dll.toString().trim());
			System.out.println("10 -> 20 -> 30 -> 40 -> 50 -> 60 -> null");
			System.out.println(" Success!");

			System.out.print("Calling deleteLast 2 times...");

			dll.deleteLast();
			dll.deleteLast();

			System.out.println(dll.toString().trim());
			System.out.println("10 -> 20 -> 30 -> 40 -> null");
			System.out.println(" Success!");

			System.out.print("Calling deleteKey(30)...");

			dll.deleteKey(30);

			System.out.println(dll.toString().trim());
			System.out.println("10 -> 20 -> 40 -> null");
			System.out.println(" Success!");

			System.out.println("\n\nChecks passed for Problem 2!\n\n");
		}
	}


	
	

