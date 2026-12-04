public class substrings {
    public static void main(String[] args) {
        String str = "abac";
        int count = 0 ;

        for (int i = 0; i < str.length(); i++) {
            for (int j = i+1; j <= str.length(); j++) {
                String s = str.substring(i,j);
                // System.out.println(str.substring(i, j));
            if(s!="abc"){
            count++;
        }
            
            }
            
        }
        
        System.out.println(count);
    }
}
