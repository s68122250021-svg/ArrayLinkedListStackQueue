public class Q2_SinglyLinkedListStudent {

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

    void insertFirst(int id, String name, double gpa) {
        Node newNode = new Node(id, name, gpa);
        newNode.next = head;
        head = newNode;
    }

    // insertLast: เพิ่มโหนดที่ท้ายลิสต์
    void insertLast(int id, String name, double gpa) {
        Node newNode = new Node(id, name, gpa);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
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
        if (head == null) return;

        if (head.id == id) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.id != id) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.id + "(" + current.name + ", GPA " + current.gpa + ")");
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    Node findMaxGPA() {
        if (head == null) return null;

        Node current = head;
        Node maxNode = head;

        while (current != null) {
            if (current.gpa > maxNode.gpa) {
                maxNode = current;
            }
            current = current.next;
        }
        return maxNode;
    }

    public static void main(String[] args) {
        Q2_SinglyLinkedListStudent list = new Q2_SinglyLinkedListStudent();

        list.insertLast(65001, "Aom", 3.45);
        list.insertLast(65002, "Beam", 3.72);
        list.insertLast(65003, "Cee", 2.98);
        list.insertLast(65004, "Dew", 3.60);
        list.insertLast(65005, "Earn", 3.15);
        list.insertLast(65006, "Fah", 3.88);

        System.out.println("Display all students:");
        list.display();

        System.out.println();
        System.out.println("Search 65003:");
        Node found = list.search(65003);
        if (found != null) {
            System.out.println("Found: " + found.name + ", GPA " + found.gpa);
        } else {
            System.out.println("Not found");
        }

        System.out.println();
        Node top = list.findMaxGPA();
        System.out.println("Max GPA student: " + top.id + " " + top.name + " GPA " + top.gpa);

        System.out.println();
        System.out.println("Delete 65002");
        list.delete(65002);
        list.display();

        System.out.println();
        System.out.println("Insert first: 65000 Zed 3.00");
        list.insertFirst(65000, "Zed", 3.00);
        list.display();
    }
}