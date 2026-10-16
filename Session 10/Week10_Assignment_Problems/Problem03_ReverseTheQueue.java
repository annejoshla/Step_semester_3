public class Problem03_ReverseTheQueue {
    static class Node {
        private final int data;
        private Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static Node reverse(Node head) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;

            current.next = previous;
            previous = current;
            current = next;
        }

        return previous;
    }

    public static Node createList(int... values) {
        Node head = null;
        Node tail = null;

        for (int value : values) {
            Node node = new Node(value);

            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }

            tail = node;
        }

        return head;
    }

    public static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        Node firstQueue = createList(1, 2, 3, 4);
        firstQueue = reverse(firstQueue);
        printList(firstQueue);

        Node secondQueue = createList(9);
        secondQueue = reverse(secondQueue);
        printList(secondQueue);
    }
}