package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        /*
        int[] arr = change(new int[]{5, 7, 1, 9}, new int[]{5, 7, 1, 8}, 2, 4);
        for (int i : arr) {
            System.out.print(i + " ");
        }
        */
    }

    public static int[] change(int[] a, int[] b, int start, int end) {
        if (end > start) {
            if (Arrays.compare(a, b) == 0) {
                int[] a2 = Arrays.copyOfRange(a, 0, a.length);
                Arrays.sort(a2);
                return Arrays.copyOfRange(a2, start, end);
            } else {
                return Arrays.copyOfRange(a, 0, a.length);
            }
        } else {
            return new int[]{};
        }
    }
}
