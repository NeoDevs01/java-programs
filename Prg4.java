import java.io.*;

public class Program4 {

    public static void main(String[] args) {
        DataInputStream in = new DataInputStream(System.in);
        int num, rem;
        try {
            System.out.print("Enter An Integer Number : ");
            num = Integer.parseInt(in.readLine());
            rem = num % 2;
            if (rem == 0) {
                System.out.println("The Given Number Is An Even Number ");
            } else {
                System.out.println("The Given Number Is An Odd Number ");
            }
        } catch (Exception e) {
            // System.out.println("Error: Invalid input. Please enter a valid integer.");
        }
    }
}