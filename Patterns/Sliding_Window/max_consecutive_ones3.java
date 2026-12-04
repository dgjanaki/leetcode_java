public class max_consecutive_ones3 {
    public static void main(String[] args) {
        int[] arr = {1,1,1,0,0,0,1,1,1,1,0};
        int k =2;
        System.out.println(maxi(arr, k));
    }


    static int maxi(int[] arr, int k){
        int flip=0;
        int remove = 0;
        int max = 0;
        int count = 0;

        for (int r = 0; r < arr.length-1; r++) {
            if(arr[r]==1){
                count++;
            }
            if(arr[r]==0){
                flip = flip + 1;
            }
            if(r-k+1>0){
                remove = remove- arr[r-k];
            }
            if(r-k+1>=k){
                if(arr[r]==arr[r+1]){
                    count++;
                }
            }
            max = Math.max(max,count);
        }
        return max;
    }
    
}

