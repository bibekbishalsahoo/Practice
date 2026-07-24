import java.util.Scanner;

public class ls{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {1,5,2,7,3};
        int target=3;

        for(int i=0;i<5;i++){
            if(arr[i] == target){
                System.out.println("Found at : "+i);
            }
        }
    }
}