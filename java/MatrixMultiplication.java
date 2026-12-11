// Exercise 29: Matrix Multiplication
import java.util.*;

public class MatrixMultiplication {
    public static void main(String[] args) throws Exception {
        int[][] a={
            {
                1,2
            }
            ,{
                3,4
            }
        }
        ,b={
            {
                5,6
            }
            ,{
                7,8
            }
        }
        ,c=new int[2][2];
        for(int i=0;i<2;i++) for(int k=0;k<2;k++) for(int z=0;z<2;z++) c[i][k]+=a[i][z]*b[z][k];
        System.out.println(Arrays.deepToString(c));
    }
}
