import java.util.HashSet;

public class mirrorException {
    public static void main(String[] args) {
        int[] arr = { 19,18,18,18,91};
        System.out.println(mirror(arr));
    }

    public static int mirror(int[] arr){
           HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int n = num;
            int ans = 0;

            while (n > 0) {
                int rem = n % 10;
                ans = ans * 10 + rem;
                n /= 10;
            }

            if (!set.contains(ans)) {
                return num;
            }
        }

        return -1;

    }
}    
