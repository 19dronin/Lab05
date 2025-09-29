import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter your age: ");
        double age = input.nextDouble();

        if(age>=21){
            System.out.println("You get a wristband");
            System.out.println("");

        }
    }
}