import java.util.ArrayList;

public class Liste{

    private ArrayList<ArrayList<Integer>> list;

    public Liste(int n){
        list = new ArrayList<>();

        for (int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
    }

    public void ajouter_arete(int s1,int s2){
        list.get(s1).add(s2);
        list.get(s2).add(s1);
    }

    public void supprimer_arete(int s1, int s2) {
        list.get(s1).remove(Integer.valueOf(s2));
        list.get(s2).remove(Integer.valueOf(s1));
    }

    public boolean contient_arete(int s1, int s2) {
        return list.get(s1).contains(s2) && list.get(s2).contains(s1) ; 
    }

    public void afficher_liste() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " -> " + list.get(i));
        }
        System.out.println(" "); 
    }

}