
public class DoublyLinkedList {

	private Node first;
	private Node last;


	public void addFirst(int key) {
		// TODO: complete this method
		Node nodeToInsert = new Node();
		nodeToInsert.key = key;
		if (first == null) {
			first = nodeToInsert;
			last = nodeToInsert;

		} else {
			nodeToInsert.next = first;
			nodeToInsert.prev = null;
			first = nodeToInsert;
		}
	}


	public void addLast(int key) {
		// TODO: complete this method
		Node nodeToInsert = new Node();
		nodeToInsert.next = null;
		nodeToInsert.key = key;
		if (first == null) {
			first = nodeToInsert;
			last = nodeToInsert;

		} else {
			last.next = nodeToInsert;
			nodeToInsert.prev = last;
			last = nodeToInsert;
		}
	}

	public void deleteFirst() {
		// TODO: complete this method
		if (first == null) {
			return;
		}
		if (first.next == null) {
			first = null;
			last = null;
			return;
		}
		first = first.next;
		first.prev = null;
	}

	public void deleteLast() {
		// TODO: complete this method
		if (last == null) {
			return;
		}
		if (last == first) {
			first = null;
			last = null;
			return;
		}
		last = last.prev;
		last.next = null;


	}


	public Node find(int key) {
		// TODO: complete this method
		Node current = first;
		if (first == null) {
			return null;
		}
		if (first.key == key) {
			return first;
		}
		while (current != null) {
			if (current.key == key) {
				return current;
			}
			current = current.next;
		}
		return null;
	}


	public boolean deleteKey(int key) {
		// TODO: complete this method
		Node current = first;
		if (first == null) {
			return false;
		}
		if (first.key == key) {
			first = first.next;
			first.prev = null;
			return true;
		}
		if (last.key == key) {
			last = last.prev;
			last.next = null;
			return true;
		}

		while (current != null) {
			if (current.key == key) {
				current.prev.next = current.next;
				current.next.prev = current.prev;
				return true;
			}
			current = current.next;
		}
		return false;
	}


	public boolean isEmpty() {
		if (first == null) {
			return true;
		}

		return false; // TODO: complete this method
	}

	@Override
	public String toString() {
		// TODO: complete this method
		if (isEmpty()) {
			return "[]";
		}
		String result = "";
		Node currentNode = first;
		result = result + currentNode.key + " -> ";
		currentNode = currentNode.next;
		while (currentNode != null) {
			result = result + currentNode.key + " -> ";
			currentNode = currentNode.next;
		}
		result = result + "null";
		return result;
	}

}
	

	

