
public class RecursiveMethods {
	
	public static void printStars(int n) {
		if (n<1)
			return;
		for (int i = 0; i < n; i++) {
			System.out.print("*");

		}
		System.out.println();
		printStars(n-1);
		for (int i = 0; i < n; i++) {
			System.out.print("*");
		}
		System.out.println();
	}
	public static void power(int base, int exponent) {
		if (exponent <= 1) {
			System.out.println(base);
			return;
		}
		power(base*base, exponent / 2);



	}

	
	
	
	public static void showMines(char[][] board, int row, int col) {
		if (isMine(board, row, col)) {
			System.out.println(board[row][col]);


			// show all mines and mine counts
		}
		else {
			recShowMines(board, row, col);
			// call the recursive helper method, recShowMines.
		}
	}

	private static void recShowMines(char[][] board, int row, int col) {

		// TODO: Implement the following algorithm using the helper methods below.
		if (!onBoard(board, row, col)) {
			return;

		}
			// If (r, c) is not a valid row and column, do nothing.
		if (!isCovered(board, row, col)) {
			return;
		}// If (r, c) is not a covered cell, do nothing.

		if (isMine(board, row, col)) {
			return;
		}
		// If the cell at (r, c) is a mine, do nothing.
		// at this point row, col is not a mine

		int adjNum = numAdjacentMines(board, row, col);
	    // count the number of adjacent cells that contain mines.

		char adjChar = (char) adjNum;

		 board[row][col] = adjChar;
		// Show the mine count instead of a covered cell at (r, c).
		if (numAdjacentMines(board, row, col) == 0){
			 recShowMines(board, row, col);
		}
	    // If the mine count is zero, do steps 1 - 6 for cells at (r-1, c), (r+1, c), (r, c-1), (r, c+1), (r-1, c-1), (r-1, c+1), (r+1, c-1), and (r+1, c+1).
		

	}
	
	private static boolean onBoard(char[][] board, int row, int col) {
		return (row >= 0 && row < board.length && col >=0 && col < board[row].length);
	}
	
	private static boolean isCovered(char[][] board, int row, int col) {
		return onBoard(board, row, col) && board[row][col] == '-';
	}
	
	private static boolean isMine(char[][] board, int row, int col) {
		return onBoard(board, row, col) && board[row][col] == '*';
	}
	
	private static int numAdjacentMines(char[][] board, int row, int col) {
		
		int count = 0;
		
		for (int i = -1; i < 2; i++)
			for (int j = -1; j < 2; j++)
				if (!(i == 0 && j == 0) && isMine(board, row-i, col-j))
					count++;
		
		return count;
		
	}



}
