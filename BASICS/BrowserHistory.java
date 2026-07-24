import java.util.Scanner;

public class BrowserHistory {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] stack = new String[100];
        int top = -1;

        while (true) {

            String command = sc.nextLine();

            
            if (command.equals("exit")) {
                break;
            }

            
            else if (command.equals("back")) {
                if (top >= 0) {
                    top--;
                }
            }

           
            else {
                
                if (command.length() > 5 &&
                    command.charAt(0) == 'o' &&
                    command.charAt(1) == 'p' &&
                    command.charAt(2) == 'e' &&
                    command.charAt(3) == 'n' &&
                    command.charAt(4) == ' ') {

                    String page = "";

                    for (int i = 5; i < command.length(); i++) {
                        page = page + command.charAt(i);
                    }

                    top++;
                    stack[top] = page;
                }
            }
        }

        if (top >= 0) {
            System.out.println(stack[top]);
        } else {
            System.out.println("No Page");
        }

        sc.close();
    }
}