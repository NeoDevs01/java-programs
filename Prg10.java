class Prg10 {
    public static void main(String args[]) {
        int a[] = {12, 45, 72, 63, 55, 96, 81, 36, 15, 78};
        int i, small, large;
        small = a[0];
        large = a[0];

        System.out.println("Given Array Elements Are :");
        for (i = 0; i <= 9; i++) {
            System.out.println("\t" + a[i]);
        }

        for (i = 1; i <= 9; i++) {
            if (small > a[i]) small = a[i];
            if (large < a[i]) large = a[i];
        }

        System.out.println("Smallest Number From Above Array Elements = " + small);
        System.out.println("Largest Number From Above Array Elements = " + large);
    }
}

