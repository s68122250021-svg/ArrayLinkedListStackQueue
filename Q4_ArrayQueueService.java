public class Q4_ArrayQueueService {

    static class Student {
        int id;
        String issue;

        Student(int id, String issue) {
            this.id = id;
            this.issue = issue;
        }
    }

    Student[] queue;
    int front;
    int rear;
    int size;
    int capacity;

    Q4_Q4_ArrayQueueService(int capacity) {
        this.capacity = capacity;
        this.queue = new Student[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    void enqueue(int id, String issue) {
        if (size == capacity) {
            System.out.println("Queue is full");
            return;
        }
        rear++;
        queue[rear] = new Student(id, issue);
        size++;
    }

    Student dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return null;
        }
        Student served = queue[front];

        for (int i = 0; i < size - 1; i++) {
            queue[i] = queue[i + 1];
        }
        queue[size - 1] = null;
        rear--;
        size--;

        return served;
    }

    Student peek() {
        if (size == 0) {
            return null;
        }
        return queue[0];
    }

    void displayQueue() {
        if (size == 0) {
            System.out.println("Front -> (empty)");
            return;
        }
        StringBuilder sb = new StringBuilder("Front -> ");
        for (int i = 0; i < size; i++) {
            sb.append(queue[i].id);
            if (i < size - 1) sb.append(" -> ");
        }
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Q4_Q4_ArrayQueueService q = new Q4_Q4_ArrayQueueService(5);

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
        Student served = q.dequeue();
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