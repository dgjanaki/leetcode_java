public class num_string_appear {
    public static void main(String[] args) {
        String[] pattern = {"a","b","c"};
        String word ="aaaaabbbbb";
        int count = 0 ;
        // for (int i = 0; i < word.length(); i++) {
        //     for (int j = i+1; j <= word.length(); j++) {
        //     for (int k = 0; k < pattern.length; k++) {
        //     if(pattern[k].equals(word.substring(i,j)))
        //         count++;
        //     }
        //     }
           
        // }
        //  System.out.println(count);
        
        for (int i = 0; i < pattern.length; i++) {
            if(word.contains(pattern[i]))
                count++;
            
        }
        System.out.println(count);
    }

    // static int appear(String[] pattern,String word){
    //     for (int i = 0; i < .length; i++) {
    //         for (int j = i; j < pattern.length; j++) {
                
    //         }
    //     }
    // }
}
