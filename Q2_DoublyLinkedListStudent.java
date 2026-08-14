public class Q2_DoublyLinkedListStudent {

    static class Node {
        int id;
        String name;
        double gpa;
        Node prev;
        Node next;

        Node(int id, String name, double gpa) {
            this.id = id;
            this.name = name;
            this.gpa = gpa;
            this.prev = null;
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
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    void insertLast(int id, String name, double gpa) {
        Node newNode = new Node(id, name, gpa);
        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
    }

    Node search(int id) {
        Node current = head;
        while (current != null) {
            if (current.id == id) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    void delete(int id) {
        Node current = head;
        while (current != null && current.id != id) {
            current = current.next;
        }
        if (current == null) return;

        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
            head = current.next;
        }

        if (current.next != null) {
            current.next.prev = current.prev;
        } else {
            tail = current.prev;
        }
    }

    void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.id);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    void displayForward() {
        System.out.print("Forward: ");
        Node current = head;
        while (current != null) {
            System.out.print(current.id);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    void displayBackward() {
        System.out.print("Backward: ");
        Node current = tail;
        while (current != null) {
            System.out.print(current.id);
            if (current.prev != null) System.out.print(" -> ");
            current = current.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Q2_DoublyLinkedListStudent list = new Q2_DoublyLinkedListStudent();

        list.insertLast(65001, "Aom", 3.45);
        list.insertLast(65002, "Beam", 3.72);
        list.insertLast(65003, "Cee", 2.98);
        list.insertLast(65004, "Dew", 3.60);
        list.insertLast(65005, "Earn", 3.15);
        list.insertLast(65006, "Fah", 3.88);

        System.out.println("Display all students:");
        list.display();

        System.out.println();
        list.displayForward();
        list.displayBackward();

        System.out.println();
        System.out.println("Search 65004:");
        Node found = list.search(65004);
        if (found != null) {
            System.out.println("Found: " + found.name + ", GPA " + found.gpa);
        }

        System.out.println();
        System.out.println("Delete 65003");
        list.delete(65003);
        list.displayForward();
        list.displayBackward();

        System.out.println();
        System.out.println("Insert first: 65000 Zed 3.00");
        list.insertFirst(65000, "Zed", 3.00);
        list.displayForward();
        list.displayBackward();
    }
}