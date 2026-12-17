public class MatrixRotate {
    public static void main(String[] args) {
        int a[][] = {
            {10, 20},
            {30, 40},
            {50, 60}
        };
        System.out.println("Matrix Rotation:");
        for(int j = 0; j < a[0].length; j++) {
            for(int i = a.length - 1; i >= 0; i--) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}