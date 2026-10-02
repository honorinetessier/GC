import java.io.File;
import java.util.Arrays;
import java.util.List;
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
      
      sc.close();
    } catch(Exception e) {
      e.printStackTrace();
    }
  }
}
