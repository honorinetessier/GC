
import java.util.LinkedList;
import java.util.Scanner;

public class AdjMatrix {

  private int n;
  private boolean directed; //false if undirected, true if directed
  private boolean weighted; // false if unweighted, true otherwise
  private float[][] adjmat;
  

  public AdjMatrix(Scanner sc){
			AdjMatrix temp=Tools.fromFiletoAdjMatrix(sc); // reads the file pointed to by sc and saves the graph into the current adjacency matrix
			this.n=temp.n;
			this.directed=temp.directed;
			this.weighted=temp.weighted;
			this.adjmat=temp.adjmat;
  }

  public AdjMatrix(int n, boolean directed, boolean weighted, float[][] adjmat) {
		this.n=n;
		this.directed=directed;
		this.weighted=weighted;
		this.adjmat=adjmat;
	}
  
  
  public void computeDegrees() {
  
  if (!this.getDirected()) { //if the graph is undirected 
	  int[] degree = this.degree();  
	  System.out.println("(Matrix) Degrees for vertices from 1 to " + degree.length + " for the given undirected graph");  
	  Tools.printArray(degree); 
  }
  else { //if the graph is directed 
	  TwoArrays pair=this.degrees();  
	  int[] indegree =pair.in();  
      int[] outdegree =pair.out();
      System.out.println("(Matrix)Indegrees for vertices from 1 to " + indegree.length + " for the given digraph");  
      Tools.printArray(indegree);
      System.out.println("(Matrix)Outdegrees for vertices from 1 to " + indegree.length + " for the given digraph");  
      Tools.printArray(outdegree);
      
	  }	
  }
  
//method to be applied only when directed=false, i.e. the graph is undirected
  public int[] degree(){
	int[] tmp=new int[this.n];
    for(int i=0;i<this.n;i++) 
    	tmp[i]=0;
    for(int i=0;i<this.n;i++)
      for(int j=0;j<this.n;j++)
        if(this.adjmat[i][j] != 0)
          tmp[i] = tmp[i] + 1 ;
    return tmp;   

  }

//method to be applied only when type=1, i.e. the graph is directed
  public TwoArrays degrees(){
	  int[] tmp1=new int[this.n]; //indegrees
	  int[] tmp2=new int[this.n]; //outdegrees
	  for(int i=0;i<this.n;i++) { 
	    tmp1[i]=0;
	    tmp2[i]=0;
	  }
    for(int i=0;i<this.n;i++)
      for(int j=0;j<this.n;j++)
        if(this.adjmat[i][j]!=0){
          tmp2[i]= tmp2[i] +1;
          tmp1[j]=tmp1[j]+1;
        }
    return(new TwoArrays(tmp1,tmp2));
        
  }

  public boolean getDirected() {
	return this.directed;
  }

  public boolean getWeighted() {
		return this.weighted;
  }

}