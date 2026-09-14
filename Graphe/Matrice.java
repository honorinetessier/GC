public class Matrice {
    private int[][] matrix ; 

    public Matrice(int n){
        matrix = new int[n][n];
        for (int i=0; i<n;i++) {
            for (int j=0; j<n; j++){
                matrix[i][j] = 0; 
            }
        }
    }

    public void ajouter_arete(int s1, int s2){
        matrix[s1][s2] = 1;
        matrix[s2][s1] = 1; 
    }

    public void enlever_arete(int s1, int s2){
        matrix[s1][s2] = 0; 
        matrix[s2][s1] = 0; 
    }

    public boolean contient_arete(int s1, int s2){
        return matrix[s1][s2] == 1 && matrix[s2][s1] == 1 ; 
    }

    public void afficher_matrice(){
        for (int i =0; i<matrix.length; i++){
            for (int j=0; j<matrix.length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(" ");
        }
        System.out.println(" ");
    }
}