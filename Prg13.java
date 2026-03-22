class A {
    int sub1, sub2, sub3;
    double tot, per;

    void read(int s1, int s2, int s3) {
        sub1 = s1;
        sub2 = s2;
        sub3 = s3;
    }
}

class B extends A {
    void find() {
        tot = sub1 + sub2 + sub3;
        per = tot / 3;
    }
}

class C extends B {
    void write() {
        System.out.println("Subject - 1 : " + sub1);
        System.out.println("Subject - 2 : " + sub2);
        System.out.println("Subject - 3 : " + sub3);
        System.out.println("TOTAL MARKS : " + tot);
        System.out.println("PERCENTAGE : " + per);
    }
}

class Prg13 {
    public static void main(String args[]) {
        C i = new C();
        i.read(72, 81, 96);
        i.find();
        i.write();
    }
}