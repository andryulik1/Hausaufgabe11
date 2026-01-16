package h2;

public class H2_main {

    public static void main(String[] args) {


        benchmark(25);
        System.out.println(java.util.Arrays.toString(array));
    }

    static int[] array = new int[1000];


    public static void benchmark(int n) {

        long start = System.nanoTime();
        int r = fibonacci(n);
        long end = System.nanoTime();
        System.out.println("Methode fibonacci, Elapsed nanoseconds: " + (end - start));
        System.out.println(r);

        start = System.nanoTime();
        r = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("Methode fibonacciCached, Elapsed nanoseconds: " + (end - start));
        System.out.println(r);

        start = System.nanoTime();
        r = fibonacciIterativ(n);
        //System.out.println(fibonacciIterativ(n)[0]);
        end = System.nanoTime();
        System.out.println( "Methode fibonacciIterativ, Elapsed nanoseconds: " + (end - start));
        System.out.println(r);


    }


    public static  int fibonacci(int n) {

        if (n == 1 || n == 2) { return 1; };

        return fibonacci(n - 1) + fibonacci ( n -2);

    }

    public static int fibonacciCached(int n) {




        if (n == 1 || n == 2) { array[n - 1] = 1; return 1; };

        if (array[n - 1] != 0) {
            return array[n - 1];
        }


        array [n - 1] = fibonacciCached(n - 1) + fibonacciCached( n -2);
       // System.out.println(" Element - " + (m - n ) + " " + array[m - n]);
        return array [n - 1];
    }

    public static int fibonacciIterativ(int n) {

        if (n == 1 || n == 2) return 1;
        int fnm2 = 1;
        int fnm1 = 1;
        int fn = 2;

        for (int i = 3; i <= n; i++) {
            fn = fnm2 + fnm1;
            fnm2 = fnm1;
            fnm1 = fn;
        }
return fn;
    }
}
