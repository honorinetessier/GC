import java.util.*;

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

  public AdjMatrix matrix_to_transpose_matrix(){
    if(!this.directed){
      return this;
    }
    float[][] m = new float[this.n][this.n];
    for (int i=0;i<this.n;i++){
      for(int j=0;j<this.n;j++){
        m[j][i]=this.adjmat[i][j];
      }
    }
    return new AdjMatrix(this.n,this.directed,this.weighted,m);
  }


  public AdjList matrix_to_transpose_list(){
    LinkedList<PairIntFloat>[] l=new LinkedList[this.n];
    for (int i = 0; i < this.n; i++) {
        l[i] = new LinkedList<>();
    }

    for(int i=0;i<this.n;i++){
      for(int j=0;j<this.n;j++){
        if(this.adjmat[i][j]!=0){
          if (weighted) {
            l[j].add(new PairIntFloat(i, this.adjmat[i][j]));
          }else{
            l[j].add(new PairIntFloat(i, 0.0f));
          }
        }
      }
    }
    
    return new AdjList(this.n,this.directed,this.weighted,l);
  }

  public boolean Exist_Path_in_AdjMatrix(List<Integer> path){

		int taille = path.size();
    for (int s : path){
      if (s>=this.n){
        System.out.println("le chemin contient des sommets que le graphe ne possède pas .");
        return false;  
      }
    }

		for(int i=1;i<taille;i++){

			int s = path.get(i-1) -1 ;
			int t = path.get(i) - 1;

			if (this.adjmat[s][t]==0){
        return false;
			}

		}

		return true;
  }

  public int[][] DFSNum(int s){
    int[] d = new int[this.n];
    int[] f = new int[this.n];
    int[] parent = new int[this.n]; //pour reconstruire le cycle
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

    return new int[][] { d, f , parent};
  }

  private int DFSNum_undirected(int s, int[] d, int[] f,int nb,int[] parent){
    nb=nb+1;
    d[s]=nb;
    for(int i=0;i<this.n;i++){
      if(this.adjmat[s][i]!=0 && d[i]==0 && parent[s]!=i){
        parent[i]=s;
        nb = DFSNum_undirected(i,d,f,nb,parent);
      }
    }
    nb=nb+1;
    f[s]=nb;

    return nb;
  }

  private int DFSNum_directed(int s, int[] d, int[] f,int nb,int[] parent){
    nb=nb+1;
    d[s]=nb;
    for(int i=0;i<this.n;i++){
      if(this.adjmat[s][i]!=0 && d[i]==0){
        parent[i]=s;
        nb = DFSNum_directed(i,d,f,nb,parent);
      }
    }
    nb=nb+1;
    f[s]=nb;

    return nb;
  }

  public void afficherTypesArcs(int[] d, int[] f) {
    System.out.println("----classification_arcs----");
    
    for (int u=0; u < this.n; u++) {
        for (int v=0; v < this.n; v++) {
            if (this.adjmat[u][v] != 0) {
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
      for(int v=0; v<this.n;v++){
        
        if (!this.directed && v == parent[u]) continue; 

        if(this.adjmat[u][v]!=0){
          if(d[v]<d[u] && f[u]<f[v]){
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
    }
    return false; 
  }


  public int[] SCC(){
    int[][] df = this.DFSNum(1);
      int[] f = df[1];

    AdjMatrix gT = this.matrix_to_transpose_matrix();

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
    for (int v = 0; v < this.n; v++) {
      if (this.adjmat[u][v] != 0 && scc[v] == 0) {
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

    for (int t = 0; t <this.n; t++){
      if (this.adjmat[s][t]!=0 && cc[t]==0){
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

