// package Patterns.Prefix_sum;

// import java.util.ArrayList;
// import java.util.List;

// public class subarray_sum_k {
//     public static void main(String[] args) {
//         int[] arr = {1,1,1};
//         int s = 2;
//         System.out.println(subarraySum(arr, s));

//     }
//     static int subarraySum(int[] arr,int s){
        import java.util.*;

public class subarray_sum_k  {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1};
        int sum=0,count=0;

        List<List<Integer>> subarrays = new ArrayList<>();

        for (int start = 0; start < arr.length; start++) {

            for (int end = start; end < arr.length; end++) {

                List<Integer> sub = new ArrayList<>();

                for (int i = start; i <= end; i++) {
                    sub.add(arr[i]);
                }
                sum=sum+sub[i,j];
                // subarrays.add(sub);
            }
        }

        System.out.println(subarrays);
    }
}
    // }
// }
