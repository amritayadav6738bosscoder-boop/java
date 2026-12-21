public class Main {
    private static class Node {
        String url;
        Node prev;
        Node next;

        Node(String url) {
            this.url = url;
        }
    }

    private static class BrowserHistory {
        private Node curr;

        BrowserHistory(String homepage) {
            curr = new Node(homepage);
        }

        void visit(String url) {
            Node newNode = new Node(url);
            newNode.prev = curr;
            curr.next = newNode;
            curr = newNode;
        }

        String back(int steps) {
            while (steps > 0 && curr.prev != null) {
                curr = curr.prev;
                steps--;
            }
            return curr.url;
        }

        String forward(int steps) {
            while (steps > 0 && curr.next != null) {
                curr = curr.next;
                steps--;
            }
            return curr.url;
        }
    }

    public static void main(String[] args) {
        BrowserHistory history = new BrowserHistory("homepage.com");
        history.visit("example.com");
        System.out.println(history.back(1));
        System.out.println(history.forward(1));
    }
}
