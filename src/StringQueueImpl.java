import java.io.PrintStream;
import java.util.NoSuchElementException;

public class StringQueueImpl implements StringQueue{
	
	Node head,tail,next = null;
	private String data;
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
	 * insert an integer to the queue
	 */
	
	public void put(String data) {
		
		Node temp = new Node(data);
		
		if (this.head == null) {
            this.head = this.tail = temp;
            return;
        }
 
        // Add the new node at the end of queue and change rear
        this.tail.next = temp;
        this.tail = temp;
		
	}

	/**
 	 * remove and return the oldest item of the queue
 	 * @return oldest item of the queue
	 * @throws NoSuchElementException if the queue is empty
	 */
	public String get() {
		
		if(isEmpty()) {
			throw new NoSuchElementException();
		}
		
		data = head.data;
		head = head.next;
		size--;
		return data;
		
	}

	 /**
	 * return without removing the oldest item of the queue
 	 * @return oldest item of the queue
	 * @throws NoSuchElementException if the queue is empty
	 */
	
	public String peek() {
		
		if(isEmpty()) {
			throw new NoSuchElementException();
		}	
		
		return head.data;
	
    }

	/**
	 * print the elements of the queue, starting from the oldest 
         * item, to the print stream given as argument. For example, to 
         * print the elements to the
	 * standard output, pass System.out as parameter. E.g.,
	 * printQueue(System.out);
	 */
	public void printQueue(PrintStream stream) {
		Node current = head;
		
		while (current != null) {
			stream.println(current.data+" ");
			current = current.next;
		}
	}

	
	
	
     /**
	 * return the size of the queue, 0 if it is empty
	 * @return number of elements in the queue
	 */
	public int size() {
		return size;
	}
	public boolean isEmpty() {
		return size == 0;
	}


	public static void main(String[] args) {
		StringQueueImpl sq = new StringQueueImpl();
		sq.put("1");
		sq.put("2");
		sq.put("3");
		sq.put("4");

		sq.printQueue(System.out);

		System.out.println(sq.peek());

		System.out.println(sq.get());
		System.out.println(sq.get());
		System.out.println(sq.get());
		System.out.println(sq.get());
		System.out.println(sq.get());

		sq.put("1");
		sq.put("2");
		sq.put("3");
		sq.put("4");

	}
}
