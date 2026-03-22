import java.io.*;

public class Prg7 {
    public static void main(String[] args) {
        // TODO Auto-generated method stub

        DataInputStream in = new DataInputStream(System.in);
        int marks;

        try
        {
            int n;
            {
                System.out.println("Enter A Number 1 - 12:");
                n= Integer.parseInt(in.readLine());
                switch(n)
                {
                    case 1:
                        System.out.println("January");
                        break;
                    case 2:
                        System.out.println("February");
                        break;
                    case 3:
                        System.out.println("March");
                        break;
                    case 4:
                        System.out.println("April");
                        break;
                    case 5:
                        System.out.println("May");
                        break;
                    case 6:
                        System.out.println("June");
                        break;
                    case 7:
                        System.out.println("July");
                        break;
                    case 8:
                        System.out.println("August");
                        break;
                    case 9:
                        System.out.println("September");
                        break;
                    case 10:
                        System.out.println("October");
                        break;
                    case 11:
                        System.out.println("November");
                        break;
                    case 12:
                        System.out.println("December");
                        break;
                    default:
                        System.out.println("Invalid Month Number");
                }

            }

        }        catch(Exception e)
        {
            // System.out.println("Error: Invalid input. Please enter a valid integer.");
        }
    }

    {
    }
}
