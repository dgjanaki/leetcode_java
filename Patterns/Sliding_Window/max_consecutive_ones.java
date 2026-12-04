public class max_consecutive_ones {
    public static void main(String[] args) {
        int nums[] = {1,0,1,1,0,1};
        System.out.println(MaxConsecutive(nums));
    }

    static int MaxConsecutive(int[] nums){
       int count = 0;
        int max = 0;
        int i= 0;
       while(i<nums.length){
             
            if(nums[i]==1){
                count++;
                
            }
            else{ 
                max =Math.max(max, count);
               count=0;
                
            }
            i++;
           
        }
        return max;
    }
}
