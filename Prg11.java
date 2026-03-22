
// Program No. 11
// Write A Java Program For Comparison of TWO Strings

import java.lang.*;

class j8 {
    public static void main(String args[]) {
        String s1 = "CSE";
        String s2 = "CSE";

        System.out.println("String-1 : " + s1);
        System.out.println("String-2 : " + s2);
        if (s1.equals(s2))
            System.out.println("Strings Are Equal");
        else
            System.out.println("Strings Are Not Equal");

        String s3 = "CSE";
        String s4 = "CSe";
        System.out.println("String-3 : " + s3);
        System.out.println("String-4 : " + s4);
        if (s3.equals(s4))
            System.out.println("Strings Are Equal");
        else
            System.out.println("Strings Are Not Equal");
    }
}
