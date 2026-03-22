class Prg12 {
    public static void main(String args[]) {
        int a[][] = { {3,3,3}, {6,6,6}, {1,1,1} };
        int b[][] = { {1,2,3}, {3,2,1}, {2,4,5} };
        int i, j;

        System.out.println("Given Matrix - A ");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print("\t" + a[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nGiven Matrix - B ");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                System.out.print("\t" + b[i][j]);
            }
            System.out.println();
        }

        System.out.println("SUM of Matrix - A and Matrix - B is");
for (i = 0; i < 3; i++) {
    for (j = 0; j < 3; j++) {
        System.out.print(" " + (a[i][j] + b[i][j]));
    }
    System.out.println();
}

    }
}


