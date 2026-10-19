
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


	public int[][] DFSNum(int s){
		int[] d = new int[this.n];
		int[] f = new int[this.n];
		int[] parent = new int[this.n]; 
		int nb = 0;
		int start=s-1;
		if(this.directed){
		for(int i=start;i<this.n;i++){
			if(d[i]==0){
			nb = DFSNum_directed(i,d,f,nb,parent);
			}
		}
		for(int i=0;i<start;i++){
			if(d[i]==0){
			nb = DFSNum_directed(i,d,f,nb,parent);
			}
		}
		}else{
			for(int i=start;i<this.n;i++){
				if(d[i]==0){
				nb = DFSNum_undirected(i,d,f,nb,parent);
				}
			}
			for(int i=0;i<start;i++){
				if(d[i]==0){
				nb = DFSNum_undirected(i,d,f,nb,parent);
				}
			}
		}

		return new int[][] { d, f ,parent};
 	}

	private int DFSNum_undirected(int s,int[] d,int[] f,int nb,int[] parent){
		nb=nb+1;
		d[s]=nb;

		for(PairIntFloat u : this.adjlist[s]){
			int v = u.getA();

			if (v!=parent[s] && d[v]==0) {
				parent[v]=s; 
				nb = DFSNum_undirected(v, d, f, nb,parent);
			}
		}
		nb=nb+1;
		f[s]=nb;
		return  nb;
	}

	private int DFSNum_directed(int s,int[] d,int[] f,int nb,int[] parent){
		nb=nb+1;
		d[s]=nb;
		for(PairIntFloat u : this.adjlist[s]){
			int v = u.getA();
			if (d[v]==0){
				parent[v]=s;
				nb = DFSNum_directed(v, d, f, nb,parent);
			}
		}
		nb=nb+1;
		f[s]=nb;
		return nb; 
	} 

	public void afficherTypesArcs(int[] d, int[] f) {
		System.out.println("----classification_arcs----");
		
		for (int u=0; u < this.n; u++) {
			for (PairIntFloat p : this.adjlist[u]) {
				int v = p.getA();
				int sommetU =u+1;
				int sommetV =v+1;
					
				if (d[u]<d[v] && f[v]<f[u]) {
					System.out.println("Arc (" + sommetU + " -> " + sommetV + ") : tree ou foward ");
					} else if (d[v]<d[u] && f[u]<f[v]) {

						System.out.println("Arc (" + sommetU + " -> " + sommetV + ") : back");
					} else {
						System.out.println("Arc (" + sommetU + " -> " + sommetV + ") : cross");
				}
			}
		}
  	}


	public boolean hasCycle(){
		int[][] df = this.DFSNum(1);
		int[] d = df[0];
		int[] f = df[1];
		int[] parent = df[2];

		return Cycle_Path(d,f,parent);
		
  }

  public boolean Cycle_Path(int[] d,int[] f, int[] parent){
    for(int u=0; u<this.n; u++){
      for(PairIntFloat p : this.adjlist[u]){
		int v = p.getA();
		if (!this.directed && v == parent[u]) continue; 
        if(d[v]<=d[u] && f[u]<f[v]){ // au cas ou il y a des boucles 
			int courant = u;
            LinkedList<Integer> cycle = new LinkedList<>();
            cycle.addFirst(courant + 1);
            while (courant !=v && courant!=-1){
              courant = parent[courant]; 
              cycle.addFirst(courant + 1);
            }
            cycle.addLast(v + 1);
            System.out.println(cycle); 
        	return true;
        }
      }
    }
    return false; 
  }

  public int[] SCC(){
	int[][] df = this.DFSNum(1);
    int[] f = df[1];

	AdjList gT = this.list_to_transpose_list();

	List<Integer> f_sommet = new ArrayList<>();
    for (int i = 0; i < this.n; i++) {
        f_sommet.add(i);
    }
	Collections.sort(f_sommet, (u, v) -> Integer.compare(f[v], f[u]));

	int[] scc = new int[this.n];
	int groupe = 0; 

	for(int u : f_sommet){
		if(scc[u]==0){
			groupe++; 
			gT.dfsSCC(u,scc,groupe);

		}
	}
	return scc; 

  }

  private void dfsSCC(int u, int[] scc, int group) {
    scc[u] = group;
    for (PairIntFloat p : this.adjlist[u]) {
        int v = p.getA();
        if (scc[v] == 0) {
            dfsSCC(v, scc, group);
        }
    }
  }	

  public int[] CC(){
    int[] cc = new int[this.n];

    int cpt = 1 ;

    if (this.directed) {
      System.out.println("echec car graphes orientés");
      return null;
    }

    for (int s = 0; s < this.n; s++){
      if (cc[s]==0) {
        DFS_CC(s,cpt,cc);
        cpt=cpt+1;
      }
    }

    return cc;
  }

  private void DFS_CC(int s, int cpt, int [] cc){
    cc[s]=cpt;

    for (PairIntFloat p : this.adjlist[s]) {
        int t = p.getA();
        if (cc[t] == 0) {
            DFS_CC(t,cpt,cc);
        }
    }

  }

  public boolean isConnected() {

    int[] comp = this.directed ? this.SCC() : this.CC();

    for (int c : comp) {
      if (c != 1) return false;
    }
    return true;
  }





}
	

	 