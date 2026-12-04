import java.util.ArrayList;
import java.util.List;

public class camelCase {
    public static void main(String[] args) {
        String s = "i got intern at geeksforgeeks";
        System.out.println(camelcase(s));
    }
    static String camelcase(String s){

        List<Character> str = new ArrayList<>();
            boolean iscapital=false;
            for (int i = 0; i < s.length(); i++) {
                 if(s.charAt(i)==' '){
                    iscapital = true ;
                    continue;
                }
                else if(iscapital==true){
                    char st = Character.toUpperCase(s.charAt(i));
                    str.add(st);
                    iscapital=false;

                }
                else{
                    str.add(s.charAt(i));
                }

                
                
            }
            StringBuilder sb = new StringBuilder();
            for ( int i = 0; i < str.size(); i++) {
                sb.append(str.get(i));
            }
            return sb.toString();
           
        
    }
}
