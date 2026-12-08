/* Working with packages */
import java.util.Scanner;

public class Main_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a message:");
        String message = sc.nextLine();
        System.out.println("The Message is " + message);
        sc.close();
    }    
}
