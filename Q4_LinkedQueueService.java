public class Q4_LinkedQueueService {

    static class Node {
        int id;
        String issue;
        Node next;

        Node(int id, String issue) {
            this.id = id;
            this.issue = issue;
            this.next = null;
        }
    }

    Node front;
    Node rear;

    void enqueue(int id, String issue) {
        Node newNode = new Node(id, issue);
        if (front == null) {
            front = newNode;
            rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    Node dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return null;
        }
        Node served = front;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return served;
    }

    Node peek() {
        return front;
    }

    void displayQueue() {
        if (front == null) {
            System.out.println("Front -> (empty)");
            return;
        }
        StringBuilder sb = new StringBuilder("Front -> ");
        Node current = front;
        while (current != null) {
            sb.append(current.id);
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        LinkedQueueService q = new LinkedQueueService();

        System.out.println("Step 1: 65001 enters queue");
        q.enqueue(65001, "Password Reset");
        q.displayQueue();

        System.out.println();
        System.out.println("Step 2: 65002 enters queue");
        q.enqueue(65002, "WiFi Problem");
        q.displayQueue();

        System.out.println();
        System.out.println("Step 3: 65003 enters queue");
        q.enqueue(65003, "Software Installation");
        q.displayQueue();

        System.out.println();
        System.out.println("Step 4: Serve 1 student");
        Node served = q.dequeue();
        System.out.println("Serve: " + served.id);
        q.displayQueue();

        System.out.println();
        System.out.println("Step 5: 65004 enters queue");
        q.enqueue(65004, "Account Locked");
        q.displayQueue();

        System.out.println();
        System.out.println("Step 6: Serve 1 student");
        served = q.dequeue();
        System.out.println("Serve: " + served.id);
        q.displayQueue();

        System.out.println();
        System.out.println("Step 7: 65005 enters queue");
        q.enqueue(65005, "Printer Problem");
        q.displayQueue();
    }
}