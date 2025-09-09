import java.io.PrintStream;
import java.util.NoSuchElementException;

public class StringStack {

    Node head;
    int size;

    StringStack() {this.head = null;}

    /**
     * @return true if the stack is empty
     */
    public boolean isEmpty(){return head == null;}

    /**
     * insert a String item to the stack
     */
    public void push(String item){
        Node temp = new Node(item);

        // check if stack (heap) is full. Then inserting an
        //  element would lead to stack overflow
        if (temp == null) {
              System.out.print("\nHeap Overflow");
            return;
        }

        // initialize data into temp data field
        temp.data = item;

        // put top reference into temp link
        temp.next = head;

        // update top reference
        head = temp;
        size++;
    }

    /**
     * remove and return the item on the top of the stack
     * @return the item on the top of the stack
     //* @throws a NoSuchElementException if the stack is empty
     */
    public Object pop() throws NoSuchElementException{

        if (isEmpty()){
            throw new NoSuchElementException();
        }

        Node tmp = head;
        head.next=head;
        size--;
        return tmp.data;
    }

    /**
     * return without removing the item on the top of the stack
     * @return the item on the top of the stack
     //* @throws a NoSuchElementException if the stack is empty
     */
    public Object peek() throws NoSuchElementException{

        if (isEmpty()){
            throw new NoSuchElementException();
        }

        return head.data;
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
        Node temp=head;
        for (int i=0;i<size;i++){
            // print node data
            System.out.println(temp.data);

            // assign temp link to temp
            temp = temp.next;
        }
    }

    /**
     * return the size of the stack, 0 if it is empty
     * @return the number of items currently in the stack
     */
    public int size(){return size;}
}
