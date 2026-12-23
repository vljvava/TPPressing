/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

/**
 *
 * @author vljva
 */
//Prestation express avec option de repassage
public class PrestationExpress extends Prestation {

    private boolean repassage; //true si le vêtement doit être repassé, false sinon

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }
    
    //Surcharge du calcul de nettoyage (coût si activé)
    @Override
    public double nettoyage(double[][] tabTarifs) {
        double total = super.nettoyage(tabTarifs);
        if (repassage) {
            total += tabTarifs[3][getCategorie() - 'A'];
        }
        return total;
    }

    @Override
    public String toString() {
        String express = super.toString() + ", Repassage : " + repassage;
        return express;
    }

    @Override
    public String versFichier() {
        return getCategorie() + " : " + repassage;
    }
}
//La classe PrestationExpress admet une phase de repassage du vêtement