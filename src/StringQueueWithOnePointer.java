import java.io.PrintStream;
import java.util.NoSuchElementException;

public class StringQueueWithOnePointer implements StringQueue{

    StringQueueWithOnePointer.Node pointer = null;
    private String data;
    private int size;

//    public class NodePointer
//    {
//
//    }

    public class Node{

        private String data;
        private StringQueueWithOnePointer.Node next;

        public Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public void put(String item) {
        StringQueueWithOnePointer.Node temp = new StringQueueWithOnePointer.Node(item);
        if(pointer == null)
        {
              temp.next = temp;
              pointer = temp;
        }
        else
        {
            temp.next = pointer.next;
            pointer.next = temp;
            pointer = temp;
        }
        size++;
        System.out.println("size: " + size);

    }

    @Override
    public String get() throws NoSuchElementException {
        String data = pointer.next.data;
        pointer.next = pointer .next.next;
        size--;
        System.out.println("size: " + size);
        if(size == 0)
        {
            pointer = null;
        }
        return data;
    }

    @Override
    public String peek() throws NoSuchElementException {
        return pointer.next.data;
    }

    @Override
    public void printQueue(PrintStream stream) {
        Node current = pointer.next;
        if(pointer == null)
        {
            stream.println("queue is empty so we cant print");
            return;
        }
        do{
            stream.println(current.data);
            current = current.next;
        }while(current != pointer.next);
    }

    @Override
    public int size() {
        return size;
    }


    public static void main(String[] args) {
        StringQueueWithOnePointer sq = new StringQueueWithOnePointer();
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
