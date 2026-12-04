class daily_temp {
    public int[] dailyTemperatures(int[] arr ) {
        int day[] = new int[arr.length];
       for(int i = 0 ; i < arr.length ; i++){
        for(int j = i+1; j < arr.length ; j++){
            if(arr[i]<arr[j]){
                day[i] = j -i;
                break;
            }
            // else if(arr[i]>arr[j]){
            //     day[i] = 0;
            // }
        }
       }
       return day;
    }
}
//i/p : [73,74,75,71,69,72,76,73]
//o/p : [1,1,4,2,1,1,0,0]