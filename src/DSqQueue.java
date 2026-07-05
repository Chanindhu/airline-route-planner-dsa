public class DSqQueue {
    private DSALinkedList queue;

    public DSqQueue() {
        queue = new DSALinkedList(); 
    }

    public void enqueue(Object value) {
        queue.insertLast(value); 
    }

    public Object dequeue() {
        return queue.removeFirst(); 
    }

    public boolean isEmpty() {
        return queue.isEmpty(); 
    }
}
