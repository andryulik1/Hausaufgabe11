package h3;



import java.util.Arrays;
import java.util.ArrayList;

public class H3_main {


    public static void main(String[] args) {



        int[] a = {5, 2, 9, 1, 10, 7, -1, 4, 7};

        int[] sorted = mergeSort(a);

        System.out.println(Arrays.toString(sorted));




    }





    public static int[] mergeSort(int[] a) {

        if (a.length <= 1) {
            return a;
        }

        int mid = a.length / 2;


        int[] left = Arrays.copyOfRange(a, 0, mid);
        int[] right = Arrays.copyOfRange(a, mid, a.length);


        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);

    }

    private static int[] merge(int[] a, int[] b) {

        int[] res = new int[a.length + b.length];



        int i = 0;
        int j = 0;
        int r = 0;



        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                res[r++] = a[i++];
            } else {
                res[r++] = b[j++];
            }
        }




        while (i < a.length) {
            res[r++] = a[i++];
        }



        while (j < b.length) {
            res[r++] = b[j++];
        }

        return res;
    }

}