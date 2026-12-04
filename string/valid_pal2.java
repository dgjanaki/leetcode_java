import java.util.Arrays;
public class valid_pal2 {
    public static void main(String[] args) {
        String str = "abca";
        int start = 0;
        int end= str.length()-1;
       while(start<=end) {
            if(str.charAt(start)==str.charAt(end)){
                    start++;
                    end--;
                
            }
            else{
                str = str.replace("str.charAt(end)"," ");
            }
            
            
        }
        System.out.println(str);
    }
    
}
