import java.util.HashMap;

public class max_sum_distinct_subarray {
    public static void main(String[] args) {
      int[] arr = {2,3,4,6,9,3,6,7};
      int k = 4;
      System.out.println(MaximumSubarray(arr, k));
      
    }

    static long MaximumSubarray(int[] arr,int k){
        int right = 0;
        int sum = 0;
        int max =0;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(right=0; right<arr.length; right++){
            sum = sum +arr[right];
            map.put(arr[right],map.getOrDefault(arr[right],0)+1);

            if(right-k+1>0){ //window is larger than k
                int leftelment = arr[right-k];
                sum=sum-leftelment;
                map.put(leftelment,map.get(leftelment)-1);

                if(map.get(leftelment)==0){
                    map.remove(leftelment);
                }
            }

            if(right-k+1>=0){  //window size is greater oe equal to k
                if(map.size()==k){
                    max = Math.max(max, sum);
                }
            }
        }
        return max;
    }

}
