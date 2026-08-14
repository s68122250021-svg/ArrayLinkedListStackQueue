import java.util.Stack;

public class Q3_UndoHistory {

    static Stack<String> stack = new Stack<>();

    // ADD: เพิ่มค่าลง stack
    static void add(String value) {
        stack.push(value);
        System.out.println("ADD " + value);
        printStack();
    }

    // UNDO: เอาค่าล่าสุดออกจาก stack
    static void undo() {
        System.out.println("UNDO");
        if (stack.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }
        String removed = stack.pop();
        System.out.println("Remove " + removed);
        printStack();
    }

    static void printStack() {
        System.out.print("Stack: ");
        for (String s : stack) {
            System.out.print(s + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        add("A");
        add("B");
        add("C");
        undo();
        add("D");
        undo();
    }
}