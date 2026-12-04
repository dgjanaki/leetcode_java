import java.util.Arrays;

public class Sentence_Sorting {
    public static void main(String[] args) {
        String str = "is2 sentence4 This1 a3";
        String[] s = str.split(" ");
        // String[] st = new String[s.length];
        System.out.println(Arrays.toString(s));

        for (int i = 0; i < s.length; i++) {
            for (int j = 1; j < s.length-i; j++) {
                // if(s[j]<s[j-1]){
                int num1 = s[j].charAt(s[j].length()-1);
                int num2 = s[j-1].charAt(s[j-1].length()-1);
                if(num1<num2){
                    String temp = s[j];
                    s[j] = s[j-1];
                    s[j-1]=temp;
                // }
                }
                    
                

            }
            
        }
        for (int i = 0; i < s.length; i++) {
             s[i] = s[i].replaceAll("[^a-zA-Z]","");
           
        }
         System.out.println(Arrays.toString(s));
         System.out.println(String.join(" ",s));

       
    }

   
}
