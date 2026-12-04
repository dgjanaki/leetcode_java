import java.util.Arrays;

public class Transpose_matrix {
    public static void main(String[] args) {
        int[][] max = {{1,2,3},{4,5,6}};
        int[][] res = new int[3][2];
        for (int i = 0; i <max.length; i++) {
            for (int j = 0; j <max[0].length; j++) {
                // res[i][j] = max[i][j];
                res[j][i] = max[i][j];

            }
            
        }
        System.out.println(Arrays.deepToString(res));
        

    }
}
