class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

public class Main {

    static Node deleteAllOccurrences(Node head, int n) {
        Node current = head;
        while (current != null) {
            Node nextNode = current.next;
            if (current.val == n) {
                if (current == head) {
                    head = nextNode;
                    if (head != null) {
                        head.prev = null;
                    }
                } else {
                    if (current.prev != null) {
                        current.prev.next = current.next;
                    }
                    if (current.next != null) {
                        current.next.prev = current.prev;
                    }
                }
            }
            current = nextNode;
        }
        return head;
    }

    static Node removeDuplicates(Node head) {
        if (head == null) {
            return null;
        }

        Node current = head;

        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                Node duplicate = current.next;
                current.next = duplicate.next;

                if (duplicate.next != null) {
                    duplicate.next.prev = current;
                }
            } else {
                current = current.next;
            }
        }

        return head;
    }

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
            System.out.println("null");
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
        // List for Q6: Delete All Occurrences
        Node head1 = new Node(10);
        Node s1 = new Node(20);
        Node t1 = new Node(10);
        Node f1 = new Node(30);
        Node fi1 = new Node(10);

        head1.next = s1;
        s1.next = t1;
        t1.next = f1;
        f1.next = fi1;

        s1.prev = head1;
        t1.prev = s1;
        f1.prev = t1;
        fi1.prev = f1;

        int n = 10;
        printForward(head1);
        head1 = deleteAllOccurrences(head1, n);
        printForward(head1);
        printBackward(head1);

        // List for Q7: Remove Duplicates
        Node head2 = new Node(10);
        Node s2 = new Node(10);
        Node t2 = new Node(20);
        Node f2 = new Node(30);
        Node fi2 = new Node(30);
        Node si2 = new Node(40);

        head2.next = s2;
        s2.next = t2;
        t2.next = f2;
        f2.next = fi2;
        fi2.next = si2;

        s2.prev = head2;
        t2.prev = s2;
        f2.prev = t2;
        fi2.prev = f2;
        si2.prev = fi2;

        printForward(head2);
        head2 = removeDuplicates(head2);
        printForward(head2);
        printBackward(head2);
    }
}
