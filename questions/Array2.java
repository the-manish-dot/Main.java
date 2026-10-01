class Array2 {
    public static void main(String[] args) {

        int a[][] = {{2, 6, 34}, {21, 33, 44}};
        int b[][] = {{14, 24, 34}, {224, 35, 453}};

        int c[][] = new int[2][3];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                c[i][j] = a[i][j] - b[i][j];
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
