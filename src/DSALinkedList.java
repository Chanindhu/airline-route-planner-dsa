public class DSALinkedList {
    protected DSAListNode head;
    protected DSAListNode tail;
    private int count; 

    protected class DSAListNode {
        private Object value;
        private DSAListNode next;
        private DSAListNode prev;

        public DSAListNode(Object value) {
            this.value = value;
            this.next = null;
            this.prev = null;
        }

        public Object getValue() {
            return value;
        }

        public void setValue(Object value) {
            this.value = value;
        }

        public DSAListNode getNext() {
            return next;
        }

        public void setNext(DSAListNode next) {
            this.next = next;
        }

        public DSAListNode getPrev() {
            return prev;
        }

        public void setPrev(DSAListNode prev) {
            this.prev = prev;
        }
    }

    public DSALinkedList() {
        head = null;
        tail = null;
        count = 0;
    }

    public void insertFirst(Object newValue) {
        DSAListNode newNd = new DSAListNode(newValue);
        if (isEmpty()) {
            head = newNd;
            tail = newNd;
        } else {
            newNd.setNext(head);
            head.setPrev(newNd);
            head = newNd;
        }
        count++;
    }

    public void insertLast(Object newValue) {
        DSAListNode newNd = new DSAListNode(newValue);
        if (isEmpty()) {
            head = newNd;
            tail = newNd;
        } else {
            tail.setNext(newNd);
            newNd.setPrev(tail);
            tail = newNd;
        }
        count++;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public Object peekFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        } else {
            return head.getValue();
        }
    }

    public Object peekLast() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        } else {
            return tail.getValue();
        }
    }

    public Object removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        } else {
            Object nodeValue = head.getValue();
            head = head.getNext();
            if (head == null) {
                tail = null; 
            } else {
                head.setPrev(null);
            }
            count--;
            return nodeValue;
        }
    }

    public Object removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        } else {
            Object nodeValue = tail.getValue();
            tail = tail.getPrev();
            if (tail == null) {
                head = null; 
            } else {
                tail.setNext(null);
            }
            count--;
            return nodeValue;
        }
    }

    public int size() {
        return count;
    }

    public Object get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        DSAListNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getValue();
    }

    public void set(int index, Object value) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        DSAListNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        current.setValue(value);
    }

    public void displayList() {
        if (isEmpty()) {
            System.out.println("List is empty");
        } else {
            DSAListNode current = head;
            while (current != null) {
                System.out.print(current.getValue() + " ");
                current = current.getNext();
            }
            System.out.println();
        }
    }
}

