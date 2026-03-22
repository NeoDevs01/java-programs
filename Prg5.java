import java.io.*;

public class Prg5 {
    public static void main(String[] args) {
        DataInputStream in = new DataInputStream(System.in);
        int num;

        try {
            System.out.print("Enter An Integer Number:");
            num = Integer.parseInt(in.readLine());
            if (num > 0)
                System.out.println("Given Number Is Positive");
            if (num < 0)
                System.out.println("Given Number Is Negative");
            if (num == 0)
                System.out.println("Given Number Is Zero");
        } catch (Exception e) {
            // System.out.println("Error: Invalid input. Please enter a valid integer.");
        }
    }

}