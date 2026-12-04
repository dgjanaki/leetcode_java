public class max_avg_subarray {
    public static void main(String[] args) {
        int[] arr = {1,12,-5,-6,50,3};
        int k =4;
        System.out.println(Average(arr, k));
    }

    static double Average(int[] arr,int k){
        float sum =0;
        float max=0;
        double avg=0f;

        for(int right=0 ; right<arr.length ; right++){
            sum = sum +arr[right];

            if(right-k+1>0){
                int leftelement = arr[right-k];
                sum = sum - leftelement;

            }
            if(right-k+1>=0){
                max=Math.max(max, sum);
            }
          avg =max/k;   
        }
        return avg;
        
    }
}
