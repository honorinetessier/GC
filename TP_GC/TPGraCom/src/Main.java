import java.io.File;
import java.util.Arrays;
import java.util.Scanner;


public class Main {

  public static void main(String args[]){

    try{
      File file= new File(args[0]); // The first argument is the name of the file containing the graph.
      
    // Unless really necessary, you should choose one representation OR the other, below
      
    //If we choose the representation by adjacency matrix
      Scanner sc = new Scanner(file);      
      AdjMatrix graphM = new AdjMatrix(sc); // The graph is now represented as an adjacency matrix
      
      // As an example, we show how to compute and display the degrees of the vertices
      graphM.computeDegrees(); //calls the function associated with a representation by adjacency matrix
    
    AdjMatrix m1 = graphM.matrix_to_transpose_matrix();
    System.out.println("matrix to matrix");
    m1.computeDegrees();
    AdjList l1 = graphM.matrix_to_transpose_list();
    System.out.println("matrix to list");
    l1.computeDegrees();
      
   // If we choose the representation by adjacency lists
      sc = new Scanner(file);
      AdjList graphL = new AdjList(sc); // The graph is now represented as an adjacency list, with weighted or unweighted nodes
      
      //Again, we show as an example how to compute the degrees
      graphL.computeDegrees(); // calls the function associated with a representation by adjacency lists
      
    AdjList l2 = graphL.list_to_transpose_list();
    System.out.println("list to list");
    l2.computeDegrees();
    AdjMatrix m2 = graphL.list_to_transpose_matrix();
    System.out.println("list to matrix");
    m2.computeDegrees(); 

    // test de chemins existant
    boolean existeL = graphL.Exist_Path_in_AdjList(Arrays.asList(1, 4, 2));
    System.out.println("Le chemin existe dans cette liste d'adjacence ? : " + existeL);

    boolean existeG = graphM.Exist_Path_in_AdjMatrix(Arrays.asList(1, 4, 2));
    System.out.println("Le chemin existe dans cette matrice ? : " + existeG);


    System.out.println("----DFSNum_matrice----");
    int[][] df_matrice = graphM.DFSNum(1);
    int[] d_matrice = df_matrice[0]; 
    int[] f_matrice = df_matrice[1];
    int[] parent_matrice = df_matrice[2];
    for (int i = 0; i < d_matrice.length; i++) {
      int sommet = i + 1;
      System.out.println("   " + sommet + "   |  " + d_matrice[i] + "  |  " + f_matrice[i] + " | "+(parent_matrice[i]+1) );
    }
    graphM.afficherTypesArcs(d_matrice, f_matrice);

    System.out.println("----DFSNum_liste----");
    int[][] df_liste = graphL.DFSNum(1);
    int[] d_liste = df_liste[0]; 
    int[] f_liste = df_liste[1];
    for (int i = 0; i < d_liste.length; i++) {
      int sommet = i + 1;
      System.out.println("   " + sommet + "   |  " + d_liste[i] + "  |  " + f_liste[i]);
    }
    graphL.afficherTypesArcs(d_liste, f_liste);
    

    System.out.println("----HasCycle_matrice----");
    System.out.println(graphM.hasCycle());

    System.out.println("----HasCycle_liste----");
    System.out.println(graphL.hasCycle());


    
    /*System.out.println("--------SCC_liste---------");
    int[] scc_matrice = graphM.SCC(); 
    for (int i = 0; i < scc_matrice.length; i++) {
        System.out.println("Sommet " + (i + 1) + " -> Groupe " + scc_matrice[i]);
    } 
      
    System.out.println("--------SCC_liste---------");
    int[] scc_liste = graphL.SCC(); 
    for (int i = 0; i < scc_liste.length; i++) {
        System.out.println("Sommet " + (i + 1) + " -> Groupe " + scc_liste[i]);
    } 
    
    */

    System.out.println("--------CC_liste---------");
    int[] cc_matrice = graphM.CC(); 
    for (int i = 0; i < cc_matrice.length; i++) {
        System.out.println("Sommet " + (i + 1) + " -> Groupe " + cc_matrice[i]);
    } 

    System.out.println("--------CC_liste---------");
    int[] cc_liste = graphL.CC(); 
    for (int i = 0; i < cc_liste.length; i++) {
        System.out.println("Sommet " + (i + 1) + " -> Groupe " + cc_liste[i]);
    } 

    
    
      sc.close();
    } catch(Exception e) {
      e.printStackTrace();
    }
  }
}
