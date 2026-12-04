public class eqivelent_string {

    public static void main(String[] args) {
        // String[] st = {"ab","c"};
        // String[] sr =;
    //     for (int i = 0; i < st.length-1; i++) {
    //         st[i] +=st[i+1];
    //     }
    //     System.out.println(String.join(st));
    // System.out.println(String.join("" , st));
    String st = "abcd";

    // System.out.println(st.split(" "));
    int mid = st.length()/2;
    System.out.println(mid);
    System.out.println(st.substring(0, mid));
    System.out.println(st.substring(mid));
    }
}