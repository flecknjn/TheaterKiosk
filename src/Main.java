import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int ageUser = 0;
        int THEATER_AGE = 21;

        System.out.println("Enter your age: ");

        ageUser = in.nextInt();

        if(ageUser >= THEATER_AGE){
            System.out.println("You get a wrist band!");
        }
    }
}