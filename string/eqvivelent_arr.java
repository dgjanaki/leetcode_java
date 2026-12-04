public class eqvivelent_arr {
    public static void main(String[] args) {
        String[] word1 = {"ab", "c"}; 
        String[] word2 = {"a", "bc"};
        String res = String.join("",word1);
        System.out.println(res);
        String res1 = String.join("",word2);
        System.out.println(res1);
        if(res.equals(res1))
            System.out.println("true");
        else
            System.out.println("false");
    
    }
}
    


