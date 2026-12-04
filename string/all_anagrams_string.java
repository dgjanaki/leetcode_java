
// import java.util.Arrays;
// public class all_anagrams_string {
//     public static void main(String[] args) {
//         String str = "cbaebabacd";
//         String p = "abc";

//     }

//     static String anagram(String str , String p){
//         String s = "";
//         int left = 0 ; 
//         for (int right = 0; right < str.length(); right++) {
//             s = "" + str.charAt(right);
//             if(right-left+1>p.length()){
//                 s = s.charAt(1);
//                 left++;
//             }
//             if(right-left+1==p.length()){
//                 char[] arr1 = s.toCharArray();
//                 char[] arr2 = p.toCharArray();
//                 Arrays.sort(arr1);
//                 Arrays.sort(arr2);
//                 if(arr1.equals(arr2))
//                     return left;//i want to write a index of the first leeter in  string which matches the p 

//             }
//             return new int[]{}
//         }
//     }
// }

import java.util.Arrays;

public class all_anagrams_string{
    public static void main(String[] args) {
        String p = "banana";
        int[] arr = new int[26];

        for (int i = 0; i < p.length(); i++) {
            arr[p.charAt(i) - 'a']++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
