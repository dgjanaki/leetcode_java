import java.util.Arrays;

public class length {
    public static void main(String[] args) {
        String s = " Hello World ";
        s.trim();
        // int mid = str.length()/2;
       String[] str =  s.split(" ");
    //    System.out.println(Arrays.toString(str));
    //    System.out.println(str.length-1);
       System.out.println(str[str.length-1].length());
       System.out.println(str.length-1);


    }
}
