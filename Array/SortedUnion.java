package Array;
public class SortedUnion {
    public static void main(String[] args) {
        int[] a = {1,1,2,4};
        int[] b = {2,4,4,5};

        int i = 0, j = 0;

        for (; i < a.length && j < b.length;) {
            if (a[i] < b[j]) {
                if (i == 0 || a[i] != a[i-1])  // is it a new value?
                System.out.println(a[i]);
                i++;
            } else if (a[i] > b[j]) {
                 if (j == 0 || b[j] != b[j-1])  // is it a new value?
                System.out.println(b[j]);
                j++;
            }  else {
                 if (i == 0 || a[i] != a[i-1])
                 System.out.println(a[i]);
                i++;
                j++;
            }
        }

        // drain remaining elements of a
        for (; i < a.length; i++) {
            System.out.println(a[i]);
        }

        // drain remaining elements of b
        for (; j < b.length; j++) {
            System.out.println(b[j]);
        }
    }
}