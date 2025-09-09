import java.io.PrintStream;
import java.util.NoSuchElementException;

public class StringStackImpl implements StringStack {

	private Node top;
	private int size;
	
	public class Node{
		
		private String data;
		private Node next;

		public Node(String data) {
			this.data = data;
			this.next = null;
		}
	}
	
	/**
	 * insert a String item to the stack
	 */
	
	public void push(String data) {
		
		Node tempNode = new Node(data);
		tempNode.next = top;
		top = tempNode;
		size++; 
		
	}
		
	/**
	 * remove and return the item on the top of the stack
	 * @return the item on the top of the stack
	 * @throws a NoSuchElementException if the stack is empty
	 */
	
	public String pop() {
		
		if(isEmpty()) {
			throw new NoSuchElementException();
		}
		
		String result = top.data;
		top = top.next;
		size--;
		return result;
		
	}

        /**
	 * return without removing the item on the top of the stack
	 * @return the item on the top of the stack
	 * @throws a NoSuchElementException if the stack is empty
	 */
	
	public String peek() { 
		
		if(isEmpty()) {
			throw new NoSuchElementException();
		}
		
		return top.data;
		
	}
	
	/**
	 * print the elements of the stack, starting from the item
         * on the top,
	 * to the stream given as argument. For example, 
	 * to print to the standard output you need to pass System.out as
	 * an argument. E.g., 
	 * printStack(System.out); 
	 */
	
	public void printStack(PrintStream stream) {
		
		Node current = top;
		
		while (current != null) {
			System.out.print(current.data+" ");
			current = current.next;
		}
		
	}

 	/**
         * return the size of the stack, 0 if it is empty
	 * @return the number of items currently in the stack
	 */
	
	public int size() {
		return size;
	}
	
	
	public boolean isEmpty() {
		return size == 0;
	}
}
