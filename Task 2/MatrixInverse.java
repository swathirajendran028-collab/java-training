public class MatrixInverse {
    public static void main(String[]args) {
        int a[][] = {
            {2, 3},
            {1, 4}};
        double c[][] = new double[2][2];
        int det = a[0][0] * a[1][1] -
                  a[0][1] * a[1][0];
        int b[][] = {
            {a[1][1], -a[0][1]},
            {-a[1][0], a[0][0]}};
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[0].length; j++) {
                c[i][j] = (double)b[i][j] / det;
            }
        }
        System.out.println("Matrix Inverse:");
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[0].length; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}