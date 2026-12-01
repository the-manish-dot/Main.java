class Array2 {
    public static void main(String[] args) {

        int c[][] = {{2, 6, 34}, {21, 33, 44}};
        int d[][] = {{14, 24, 34}, {224, 35, 453}};

        int e[][] = new int[2][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                c[i][j] = c[i][j] -d[i][j];
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(e[i][j] + " ");
            }
            System.out.println();
        }
    }
}
