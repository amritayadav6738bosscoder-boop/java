class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

public class Main {
    static void printForward(Node head) {
        Node current = head;
        
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    static void printBackward(Node head) {
        if (head == null) {
            return;
        }

        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        while (tail != null) {
            System.out.print(tail.val);
            if (tail.prev != null) {
                System.out.print(" <-> ");
            }
            tail = tail.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        
        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);

        
        head.next = second;
        second.next = third;
        third.next = fourth;

        
        second.prev = head;
        third.prev = second;
        fourth.prev = third;

        printForward(head);
        printBackward(head);
    }
}
