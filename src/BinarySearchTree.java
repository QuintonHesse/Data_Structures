import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {

	private Node root;

	public int nodeCount() {
		// TODO write this method.
		if (root == null) {
			return 0;
		}
		int numNodes = nodeCountHelper(root);
			return numNodes;

	}
	private int nodeCountHelper(Node currentNode) {
		if (currentNode == null)
			return 0;

		int numLeftNodes = nodeCountHelper(currentNode.left);//example from class videos
		int numRightNodes = nodeCountHelper(currentNode.right);
		return numLeftNodes + numRightNodes + 1;
	}
	
	public int leafCount() {
		// TODO write this method.
		if (root == null) {
			return 0;
		}
		int numLeafs = leafCountHelper(root);
		return numLeafs;

	}
	private int leafCountHelper(Node root) {
		if (root == null)
			return 0;
		int numLeftNodes = leafCountHelper(root.left);
		if (root.left == null && root.right == null) {
			return 1;
		}

		int numRightNodes = leafCountHelper(root.right);
		if (root.right == null && root.left == null) {
			return 1;
		}
		return numLeftNodes + numRightNodes;

	}

	public int height() {
		// TODO write this method.
		if (root == null) {
			return 0;
		} //tried doing below part myself but had to look up methods, source used below, method is from source, helper method is my idea
		//helper method was required to not break assignment5checks
		//https://www.geeksforgeeks.org/dsa/find-the-maximum-depth-or-height-of-a-tree/
		int height = heightHelper(root);
		return height;

	}
	private int heightHelper(Node root) {
		if (root == null) {
			return 0;
		}
		int leftHeight = heightHelper(root.left);
		int rightHeight = heightHelper(root.right);
		if (leftHeight > rightHeight) {
			return leftHeight + 1;
		}
		if (leftHeight == rightHeight) {
			return leftHeight + 1;

		}
		else{
			return rightHeight + 1;
		}
	}

	public void printLevel(int level) {
		if (root == null) {
			return;
		}
		printLevelHelper(root, level);






		// TODO write this method.		
	}
	private int[] printLevelHelper(Node root, int level) {//solution has major problems
		int[] result = new int[2];
		if (root == null) {
			return null;
		}
		Queue<Node> queue = new LinkedList<>();
		queue.add(root);
		int levelCount = 1;
		while (!queue.isEmpty()) {
			int size = queue.size();
			for (int i = 0; i < size; i++) {
				Node current = queue.poll();
				if (level == levelCount) {
					System.out.print(current.key+ " ");
				}
				levelCount++;
				if (current.left != null) {
					queue.add(current.left);
				}
				if (current.right != null) {
					queue.add(current.right);
				}




			}
		}
		return result;


	}

	
	public void insert(int key, String value) {
		if (root == null) {
			root = new Node();
			root.key = key;
			root.value = value;
			return;
		}

		insertHelper(root, key, value);

	}

	private void insertHelper(Node currentNode, int key, String value) {

		if (key < currentNode.key) {
			if (currentNode.left == null) {
				Node nodeToInsert = new Node();
				nodeToInsert.key = key;
				nodeToInsert.value = value;
				currentNode.left = nodeToInsert;
				return;
			}
			insertHelper(currentNode.left, key, value);

		} else {
			if (currentNode.right == null) {
				Node nodeToInsert = new Node();
				nodeToInsert.key = key;
				nodeToInsert.value = value;
				currentNode.right = nodeToInsert;
				return;
			}
			insertHelper(currentNode.right, key, value);
		}

	}

}
