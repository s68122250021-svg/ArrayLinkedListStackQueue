public class Q2_CircularLinkedListStudent {

    static class Node {
        int id;
        String name;
        double gpa;
        Node next;

        Node(int id, String name, double gpa) {
            this.id = id;
            this.name = name;
            this.gpa = gpa;
            this.next = null;
        }
    }

    Node head;
    Node tail;

    void insertFirst(int id, String name, double gpa) {
        Node newNode = new Node(id, name, gpa);
        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }
        newNode.next = head;
        head = newNode;
        tail.next = head;
    }

    void insertLast(int id, String name, double gpa) {
        Node newNode = new Node(id, name, gpa);
        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }

    Node search(int id) {
        if (head == null) return null;
        Node current = head;
        do {
            if (current.id == id) {
                return current;
            }
            current = current.next;
        } while (current != head);
        return null;
    }

    void delete(int id) {
        if (head == null) return;

        if (head == tail && head.id == id) {
            head = null;
            tail = null;
            return;
        }

        if (head.id == id) {
            head = head.next;
            tail.next = head;
            return;
        }

        Node current = head;
        do {
            if (current.next.id == id) {
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                return;
            }
            current = current.next;
        } while (current != head);
    }

    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        int count = 0;
        int totalToShow = countNodes() * 2;

        while (count < totalToShow) {
            System.out.print(current.id);
            System.out.print(" -> ");
            current = current.next;
            count++;
        }
        System.out.println("...");
    }

    int countNodes() {
        if (head == null) return 0;
        int count = 1;
        Node current = head.next;
        while (current != head) {
            count++;
            current = current.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Q2_CircularLinkedListStudent list = new Q2_CircularLinkedListStudent();

        list.insertLast(65001, "Aom", 3.45);
        list.insertLast(65002, "Beam", 3.72);
        list.insertLast(65003, "Cee", 2.98);
        list.insertLast(65004, "Dew", 3.60);
        list.insertLast(65005, "Earn", 3.15);
        list.insertLast(65006, "Fah", 3.88);

        System.out.println("Display 2 rounds to prove circular link:");
        list.display();

        System.out.println();
        System.out.println("Search 65005:");
        Node found = list.search(65005);
        if (found != null) {
            System.out.println("Found: " + found.name + ", GPA " + found.gpa);
        }

        System.out.println();
        System.out.println("Delete 65003");
        list.delete(65003);
        list.display();

        System.out.println();
        System.out.println("Insert first: 65000 Zed 3.00");
        list.insertFirst(65000, "Zed", 3.00);
        list.display();
    }
}