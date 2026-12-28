package Array;

public class LinearSearch {

    public static int search(int arr[], int num) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == num) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int arr[] = {6, 7, 8, 9, 4, 8};
        int num = 8;

        int result = search(arr, num);

        System.out.println(result);
    }
}