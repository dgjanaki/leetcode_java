public class palindromic_substring {
    public static void main(String[] args) {
        String s = "abc";
        System.out.println(palindrome(s));
    }

    static int palindrome(String s){
        int count=0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i+1; j <= s.length(); j++) {
                char[] ch = s.substring(i, j).toCharArray();
                int start = 0;
                int end = ch.length-1;
                

                while(start<=end){
                    char temp = ch[start];
                    ch[start] = ch[end];
                    ch[end] = temp;
                    start++;
                    end--;
                }
                if(new String(ch).equals(s.substring(i,j))){
                    count++;
                }
                
            }
            
        }
        return count;
    }
}
