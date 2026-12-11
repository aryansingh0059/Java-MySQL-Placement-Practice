// Exercise 28: Matrix Addition
import java.util.*;

public class MatrixAddition {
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
        for(int i=0;i<2;i++) for(int k=0;k<2;k++) c[i][k]=a[i][k]+b[i][k];
        System.out.println(Arrays.deepToString(c));
    }
}
