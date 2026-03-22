public class Program1 {

}

public static void main(String[] args) {
    // TODO Auto-generated method stub
    DataInputStream in = new DataInputStream(System.in);
    int b, h;
    double area;

    try

    {
        System.out.print("Enter Base Value :");
        b = Integer.parseInt(in.readLine());
        System.out.print("Enter Height Value:");
        h = Integer.parseInt(in.readLine());
        area = 0.5 * b * h;
        System.out.println("AREA OF TRINAGLE:" + area);
    } catch (Exception e) {
    }

}
