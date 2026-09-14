import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        int[] vec = {1,2,3,4,5}; 
        int[][] matrix = new int[5][5]; //créer une matrice vide 5*5
        ArrayList<Integer> list = new ArrayList<>();

        Matrice m = new Matrice(5); 
        m.ajouter_arete(0,3);
        m.ajouter_arete(2,4); 
        m.ajouter_arete(3,2);
        m.afficher_matrice(); 
        m.parcours_BFS(); 
        m.parcours_DFS(); 


        Liste l = new Liste(5);
        l.afficher_liste(); 
        l.ajouter_arete(0,3);
        l.ajouter_arete(2,4); 
        l.ajouter_arete(3,2);
        l.afficher_liste(); 

    }

}