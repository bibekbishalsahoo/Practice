import java.util.Scanner;

public class main {

    static int stack[] = new int[10];
    static int top = -1;

    static void push(int x) {
        if (top == 9) {
            System.out.println("Stack Overflow");
        } else {
            top++;
            stack[top] = x;
        }
    }

    static void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            System.out.print(stack[top] + " ");
            top--;
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            push(x);
        }

        System.out.print("Output: ");

        while (top != -1) {
            pop();
        }
    }
}
