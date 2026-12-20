class Node {
    int val;
    Node next;
    Node prev;
}

public class Main {
    static Node insertEnd(Node head, int val) {
        Node newNode = new Node();
        newNode.val = val;
        if (head == null) {
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        return head;
    }
    static Node insertBeg(Node head) {
        Node newNode = new Node();
        newNode.val = 999;
        newNode.next = head;

        if (head != null) {
            head.prev = newNode;
        }
        return newNode;
    }
    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val);
            if (temp.next != null) {
                System.out.print(" <-> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node head = null;
        head = insertEnd(head, 10);
        head = insertEnd(head, 20);
        head = insertEnd(head ,30);
        head = insertBeg(head);
        printList(head);
    }
}
