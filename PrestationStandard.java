/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

/**
 *
 * @author vljva
 */
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    @Override
    public double nettoyage(double[][] tabTarifs) {
        return super.nettoyage(tabTarifs) + detachage(tabTarifs) + tabTarifs[3][getCategorie() - 'A'];
    }

    @Override
    public String toString() {
        String standard = super.toString();
        return standard;
    }

    @Override
    public String versFichier() {
        return getCategorie() + "";
    }
}
