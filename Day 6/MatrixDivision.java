public class MatrixDivision {
    public static void main(String[]args) {
        int a[][] = {
            {10, 20},
            {30, 40},
            {50, 60}};
        int b[][] = {
            {2, 4},
            {5, 8},
            {10, 12}};
        double c[][] = new double[3][2];
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[0].length; j++) {
                c[i][j] = a[i][j] / b[i][j];
            }
        }
        System.out.println("Matrix Division:");
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[0].length; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
