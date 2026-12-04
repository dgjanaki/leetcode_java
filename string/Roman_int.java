public class Roman_int {
    public static void main(String[] args) {
        String str = "MCMXCIV";
        int max = 0;
        char I = '1';
        char V = '5';
        char X = '10';
        char L = '50';
        char C = '100';
        char D = '500';
         char M = '1000';

         for(int i = 0 ; i<str.length();i++){
            for (int j = i+1; j < str.length; j++) {
                if(str.charAt(i)>(str.charAt(j))){

                    max = Math.max(max, str.charAt(i));
                    int p = max + str.charAt(i);

                }
                else{
                    max = max-str.charAt(i);
                }
            }
            return max;
        }
    }
}
