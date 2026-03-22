public class Program3 {

    int length, width, area;

    public Program3(int l, int w) {
        length = l;
        width = w;
    }

    void find() {
        area = length * width;
    }

    void display() {
        System.out.println("AREA OF RECTANGLE :" + area);
    }

}
