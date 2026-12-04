// digits = [1,2,3]
// Output: [1,2,4]

import java.util.Arrays;

public class plus_one {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int num = 0;
        for (int i = 0; i < arr.length; i++) {
            num = num*10 +arr[i];
        }
        int res = num+1;
        // System.out.println(res);
    char[] a = Integer.toString(res).toCharArray();

        System.out.println(Arrays.toString(a));


        
    
    }
           
}
