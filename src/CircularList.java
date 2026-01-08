
public class CircularList {

	Node current;
	Node first;
	Node point;

	public void insert(int key) {
		// TODO: complete this method
		Node nodeToInsert = new Node();
		nodeToInsert.key = key;
		if (current == null) {
			current = nodeToInsert;
			first = nodeToInsert;

		} else {
			current.next = nodeToInsert;
			current = current.next;
			current.next = first;
		}
	}

	public void delete() {
		// TODO: complete this method
		Node previousNode = first;
		if (current == null) {
			return;
		}
		/*if (current.next == current) {
			current = null;
			first = null;
			return;
		}*/
		while (previousNode.next != current) {
			previousNode = previousNode.next;
		}
		previousNode.next = current.next;
		current = current.next;

		if (current == first) {
			first = current.next;
			previousNode.next = current.next;
			current = current.next;
			return;
		}
		if (current.next == first) {
			previousNode.next = first;
			current = current.next;
			return;
		}
	}





	public Node find(int key) {
		Node currentNode = first;
		if (current == null) {
			return null;
		}
		if (currentNode.key == key) {
			return currentNode;
		}
		currentNode = currentNode.next;
		while (currentNode != first) {
			if (currentNode.key == key) {
				return currentNode;
			}
			currentNode = currentNode.next;
		}
		return null; // TODO: complete this method
	}


	public void deleteKey(int key) {
		// TODO: complete this method
		Node previousNode = current;
		if (current == null) {
			return;
		}
		if (current == current.next) {
			current = null;
			return;
		}

		if (current.key == key) {
			previousNode.next = current.next;
			return;
		}
		Node currenttemp = current.next;
		while (current != currenttemp) {

			if (current.key == key) {
				previousNode.next = current.next;
				return;
			}
			previousNode = current;
			current = current.next;
		}
	}

	public void step() {
		if (first == null) {
			return;
		}

		// TODO: complete this method
		current = current.next;

	}

	public Node peek() {
		if (current == null) {
			return null;
		}// TODO: complete this method
		return current;
	}

	public boolean isEmpty() {
		if (current == null) {
			return true;
		}
		return false; // TODO: complete this method
	}


	@Override
	public String toString() {
		if (current == null) {
			return "[]";
		}
		String result = "[";
		Node currentNode = current;
		point = current;
		result = result + currentNode.key + " -> ";
		currentNode = current.next;
		if (current == current.next){
			result = result + currentNode.key;
			return result + "]";

		}

		while (currentNode.next != point) {
			result = result + currentNode.key + " -> ";
			currentNode = currentNode.next;
		}

		result = result + " ]";
		return result;
	}
}


		// TODO: complete this method





