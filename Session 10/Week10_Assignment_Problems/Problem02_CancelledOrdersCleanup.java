public class Problem02_CancelledOrdersCleanup {
    static class Node {
        private final int data;
        private Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static Node removeAll(Node head, int code) {
        while (head != null && head.data == code) {
            head = head.next;
        }

        Node current = head;

        while (current != null && current.next != null) {
            if (current.next.data == code) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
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
        Node firstOrders = createList(5, 3, 5, 8, 5);
        firstOrders = removeAll(firstOrders, 5);
        printList(firstOrders);

        Node secondOrders = createList(5, 5, 5);
        secondOrders = removeAll(secondOrders, 5);
        printList(secondOrders);
    }
}