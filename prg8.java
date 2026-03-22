import java.io.*;

public class prg8 {
    public static void main(String[] args) {
        DataInputStream in = new DataInputStream(System.in);
        int num, temp, rem, rev;

        try {
            System.out.print("Enter An Integer Number:");
            num = Integer.parseInt(in.readLine());
            temp = num;
            rev = 0;

            while (num != 0) {
                rem = num % 10;
                rev = rev * 10 + rem;
                num = num / 10;
            }
            if (rev == temp)
                System.out.println("Given Number" + temp + " Is A PRIME Number");
            else
                System.out.println("Given Number" + temp + " Is NOT A PRIME Number");
        } catch (Exception e) {
        }
    }

}
