import java.util.*;

public class Main {
    public static void main(String[] args) {
        //int[] arr = new int[10000];
        //Random r = new Random(10000);

        /*
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(10000);
        }
        */

        //int key = r.nextInt(10000);
        long start = System.nanoTime();
        //int result = linearSearch(arr, key);
        int res = nestedloops(10000);
        long end = System.nanoTime();

        long elapsed = end - start;
        //System.out.println("Result: " + result);
        System.out.println("Count: " + res);
        System.out.println("Time: " + elapsed + " nanoseconds");
    }

    public static int linearSearch(int[] A, int key) {
        for (int i = 0; i < A.length; i++) {
            if (A[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int nestedloops(int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }
        return count;
    }
}