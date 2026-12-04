// package Two_Pointers;
// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.List;

// // when we create a subarray there sum  will be 0
// public class sum3 {
//     public static void main(String[] args) {
//         int[] nums = {-1,0,1,2,-1,-4};
//         System.out.println(sum(nums));
//     }    

//     static List<List<Integer>> sum(int[] nums){
//      List<List<Integer>> res = new ArrayList<>();
//         Arrays.sort(nums);//Sort an array

//      int n =nums.length;
//      for (int i = 0; i < n-2; i++) {
//         int j=i+1;
//         int k = n-1;
        
        
//         if(i>0 && nums[i]==nums[i-1]) continue; //checking the duplicate

//         while(j<k){
//             int sum = nums[i] +nums[j] +nums[k];
//             if(sum==0){
//                 res.add(Arrays.asList(nums[i],nums[j],nums[k]));
//                 while (j<k && nums[j] == nums[j+1]) {
//                     j++;                    
//                 }
//                  while (j<k && nums[k] == nums[k-1]) {
//                     k--;                    
//                 }
//                 j++;
//                 k--;
//             }
//             else if(sum>0){
//                 k--;
//             }
//             else{
//                 j++;
//             }
//         }
//      }
//      return res;
//     }
// }

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sum3{
    public static void main(String[] args) {
        int[] arr = {1,2,0,1,0,0,0,0};
        System.out.println(sum(arr));
    }

    static List<List<Integer>> sum(int[] arr){
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(arr);
        int sum =0;
        for (int i = 0; i < arr.length-2; i++) {
            if(i>0 && arr[i]==arr[i-1])
                continue;
            int j = i+1;
            int k = arr.length-1;
            while(j<k){
                sum = arr[i]+arr[j]+arr[k];
                if(sum==0){
                    res.add(Arrays.asList(arr[i],arr[j],arr[k]));
                    while(j<k && arr[j]==arr[j+1])
                        j++;
                    while(j<k && arr[k]==arr[k-1])
                        k--;
                    j++;
                    k--;
                }
                else if(sum>0){
                    k--;
                }
                else{
                    j++;
                }
            }
        }
        return res;
    }
}
