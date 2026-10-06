
import java.util.*;


public class AdjList {

	private int n;
	private boolean directed; //false if undirected, true if directed
	private boolean weighted; // false if unweighted, true otherwise
	private LinkedList<PairIntFloat>[] adjlist;// adjacency list with successor number and weight (convention here: no weight=0 weight)
	

	public AdjList(Scanner sc){ // reads the file pointed to by sc and saves the graph into the current adjacency list
	    
		AdjList temp=Tools.fromFiletoAdjList(sc);
		this.n=temp.n;
		this.directed=temp.directed;
		this.weighted=temp.weighted;
		this.adjlist=temp.adjlist;
	  	}
	
	public AdjList(int n, boolean directed, boolean weighted, LinkedList<PairIntFloat>[] adjlist) {
		this.n=n;
		this.directed=directed;
		this.weighted=weighted;
		this.adjlist=adjlist;
	}
	    
	public void computeDegrees() {   	  	
	
	if (!this.getDirected()) { // if the graph is undirected, whether weighted or not
		int[] degree = this.degree();
		System.out.println("(List) Degrees for vertices from 1 to " + degree.length + " for the given undirected graph");  
        Tools.printArray(degree);
    }
	else { 					//if the graph is directed directed, whether weighted or not
        TwoArrays pair=this.degrees();
       	int[] indegree = pair.in(); 
       	int[] outdegree = pair.out();
        System.out.println("(List) Indegrees for vertices from 1 to " + indegree.length + " for the given digraph");  
        Tools.printArray(indegree);
        System.out.println("(List) Outdegrees for vertices from 1 to " + indegree.length + " for the given digraph");  
        Tools.printArray(outdegree);
  	  }	  
    
  }	  

	//method to be applied only when directed=false
	public int[] degree(){
		int[] tmp=new int[this.n];
	    for(int i=0;i<this.n;i++) 
	    	tmp[i]=0;
	    	for(int i=0;i<this.n;i++) {
	    		 for(PairIntFloat pair:adjlist[i])
	    			tmp[i]=tmp[i]+1;
	    	}
	    	return(tmp);
	  }
	
	//method to be applied only when directed=true
	  public TwoArrays degrees(){
		  int[] tmp1=new int[this.n]; //indegrees
		  int[] tmp2=new int[this.n]; //outdegrees
		  for(int i=0;i<this.n;i++) { 
		    tmp1[i]=0;
		    tmp2[i]=0;
		  }
    	for(int i=0;i<this.n;i++) {
    		for(PairIntFloat pair:adjlist[i]) {
    			tmp2[i]=tmp2[i]+1;
    		    tmp1[pair.getA()]=tmp1[pair.getA()]+1;
    		}
    	}	
	    return(new TwoArrays(tmp1,tmp2));        
	  }
		
	  
	  public boolean getDirected() {
			return this.directed;
		}
	  public boolean getWeighted() {
			return this.weighted;
		}

	public AdjList list_to_transpose_list(){
		if(!this.directed){
			return this;
		}
		LinkedList<PairIntFloat>[] T=new LinkedList[this.n];
    	for (int i = 0; i < this.n; i++) {
        	T[i] = new LinkedList<>();
    	}
		
		for (int i =0; i<n;i++){
			for (PairIntFloat s : this.adjlist[i]){
				T[s.getA()].add(new PairIntFloat(i,s.getB()));
			}
		}
		return new AdjList(this.n,this.directed,this.weighted,T);
	}

	public AdjMatrix list_to_transpose_matrix(){
		float[][] M = new float[this.n][this.n];

		if(this.weighted){
			for(int i=0;i<n;i++){
				for (PairIntFloat s : this.adjlist[i]){
					M[s.getA()][i]=s.getB();
				}
			}
			
		} else {
			for(int i =0;i<n;i++){
				for(PairIntFloat s : this.adjlist[i]){
					M[s.getA()][i]=1;
				}
			}
		}

		return new AdjMatrix(this.n,this.directed,this.weighted,M); 

	}

	public boolean Exist_Path_in_AdjList(List<Integer> path){

		int taille = path.size();
		for (int s : path){
      		if (s>=this.n){
        		System.out.println("le chemin contient des sommets que le graphe ne possède pas .");
        		return false;  
      		}
    	}

		for(int i=1;i<taille;i++){

			int s = path.get(i-1) - 1 ;
			int t = path.get(i) - 1 ;
			boolean find=false;

			for(PairIntFloat p : this.adjlist[s]){

				if (p.getA()==t){

					find=true;
					break;
				}
			}

			if (find==false){

				return false;
			}		

		}

		return true;

	}



}
	

	 