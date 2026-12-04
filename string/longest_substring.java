public class longest_substring {
    public static void main(String[] args) {
        String str = "babad";
        System.out.println(longsub(str));
    }
    static String longsub(String str){
        String res = " ";
        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {
                // System.out.println(str.substring(i, j));
                if(fun(str,i,j)==true){
                    if((j-i+1)>res.length())
                        res = str.substring(i,j+1);

                }
                
            }
            
        }
    return res;
    }

    static boolean fun(String str , int i , int j){
        while(i<j){
            if(str.charAt(i)!=str.charAt(j))
                return false;

            i++;
            j--;
        }
        return true;
    }
}
