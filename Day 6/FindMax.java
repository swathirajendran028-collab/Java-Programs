public class FindMax {
    public static void main(String[] args) {
        int a[][] = {
            {42, 25, 66},
            {39, 89, 45},
            {66, 88, 54}
        };
        for(int j = 0; j < a[0].length; j++) {
            int max = 0;

            for(int i = 0; i < a.length; i++) {
                if(a[i][j] > max) {
                    max = a[i][j];
                }
            }
            System.out.println("Maximum in Column "  + max);
        }
    }
}