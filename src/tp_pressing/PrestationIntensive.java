/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

/**
 *
 * @author vljva
 */
//Prestation intensive avec majoration selon type de tâche
public class PrestationIntensive extends PrestationStandard {
    
    //Type de tâche spécifique et tableau des majorations correspondantes
    private int typeTache;
    private static final double[] MAJORATIONS = {0.10 , 0.20 , 0.30 , 0.40};
    
    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }
    
    @Override
    public double nettoyage(double[][] tabTarifs) {
        double totalStandard = super.nettoyage(tabTarifs);
        double majoration = MAJORATIONS[typeTache - 1];
        return totalStandard * (1 + majoration);
    }
    
     //Méthode toString
    @Override
     public String toString(){
        String intensive = super.toString() + ", Le type de tâche est " + typeTache;
        return intensive;
    }
    
    @Override
    public String versFichier() {
        return getCategorie() + " : " + typeTache;
    }
}
//La classe PrestationIntensive est une sous classe de la classe PrestationStandard