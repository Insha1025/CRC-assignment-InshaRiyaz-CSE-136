class Symmetric {
    public static void main(String[] args) {
        int a[][] = {{1,2,3},{2,4,5},{3,5,6}};
        boolean isSymmetric = true;

        for(int i=0;i<3;i++) {
            for(int j=0;j<3;j++) {
                if(a[i][j] != a[j][i]) {
                    isSymmetric = false;
                    break;
                }
            }
        }

        System.out.println(isSymmetric ? "Symmetric" : "Not Symmetric");
    }
}