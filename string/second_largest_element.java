public class second_largest_element {
    public static void main(String[] args) {
        String str = "dfa12321afd";
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i)>'a' || str.charAt(i)<'z')
                continue;
            // if(str.charAt(i)>first)
            //     first = str.charAt(i);
            //     second = 0;
            else{
                
                first = str.charAt(i+1);
                second = str.charAt(i);
            }
                

        }
        System.out.println(second);
    }
}
