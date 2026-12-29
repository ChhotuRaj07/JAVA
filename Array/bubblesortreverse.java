package Array;

import java.util.Arrays;

public class bubblesortreverse {
    public static void main(String[] args) {
        // just taking a array and solved it through reverse order ..
         int array [] = {2,8,9,7,2,6};
        //  we are using bubble short to solved this
        for (int i =  0; i < array.length -1 ; i++){
            for (int j = 0; j < array.length -1; j++ ){
                if (array[j] < array[j+1]){
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(array));
    }
    
}
