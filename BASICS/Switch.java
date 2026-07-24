import java.util.Scanner;
public class Switch{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the  number : ");
        int number= sc.nextInt();
        int a=4;
        int b=5;
        switch(number){
            case 1:
                System.out.println("addition="+(a+b));
                break;
            case 2:
                System.out.println("subtraction="+(a-b));
                break;
            case 3:
                System.out.println("multiplication="+(a*b));
                break;
            default:
                System.out.println("division="+(a/b));           


        }

    }
}
