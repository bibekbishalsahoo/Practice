class Main {

    static int top = -1;
    static int stack[] = new int[10];

    static void push(int x) {
        if (top == 9) {
            System.out.println("Stack Overflow");
        } else {
            top = top + 1;
            stack[top] = x;
        }
    }

    static void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println("Deleted " + stack[top]);
            top = top - 1;
        }
    }

    static void peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top Element = " + stack[top]);
        }
    }

    static void display() {
        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Stack Elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }

    public static void main(String args[]) {

        push(12);
        push(78);
        push(69);
        push(32);
        push(55);

        pop();
        peek();
        display();
    }
}