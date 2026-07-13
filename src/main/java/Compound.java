
import java.io.*;

class Compound {
    public static void main(String args[])
    {
        double principal = 10000, rate = 10.25, time = 5;

        /* Calculate compound interest */
        double amount = principal *
                (Math.pow((1 + rate / 100), time));
        double CI = amount - principal;

        System.out.println("Compound Interest is "+ CI);
        System.out.println("Total Amount is"  + amount);
    }
}
// This code is contributed by Anant Agarwal.