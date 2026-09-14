import java.util.PriorityQueue;
import java.util.Queue;
import java.util.LinkedList; 


public class Matrice {
    private int[][] matrix ; 

    public Matrice(int n){
        matrix = new int[n][n]; //directement initialisé à 0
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
        return matrix[s1][s2] == 1 ; 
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

    public void parcours_BFS(){
        boolean[] visited = new boolean[matrix.length]; 
        for (int i=0;i<matrix.length;i++){
            if (visited[i] == false) {
               visited = BFS(i,visited);
            }
        }
        System.out.println(" "); 

    }

    public boolean[] BFS(int s,boolean[] visited){
        Queue<Integer> queue = new LinkedList<>();
        queue.add(s);
        while (!queue.isEmpty()){
            int t = queue.poll();
            if (!visited[t]){
                visited[t]=true; 
                System.out.println("Sommet visité : " + t);
                for (int i=0;i<matrix.length;i++){
                    if (matrix[t][i]!=0 && !visited[i]){
                        queue.add(i);
                    }
                }
            }
        }
        return visited; 
    }

    public void parcours_DFS(){
        boolean[] visited = new boolean[matrix.length]; 
        for (int i=0;i<matrix.length;i++){
            if (visited[i] == false) {
               visited = DFS(i,visited);
            }
        }
        System.out.println(" "); 
    }

    public boolean[] DFS(int s, boolean[] visited){
        visited[s] = true;
        System.out.println("Sommet visité : " + s);
        for (int i=0;i<matrix.length;i++){
            if(matrix[s][i]!=0 && !visited[i]){
                visited = DFS(i,visited);
            }
        }
        return visited; 
    }

}