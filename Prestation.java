/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

/**
 *
 * @author vljva
 */
//Classe abstraite, modèle de base pour tous les types de prestations
public abstract class Prestation {
    
    //Attributs, catégorie du vêtement (A : léger, B : poids moyen, C : lourd)
    private char categorie;

    //Constructeur, initialisation de la catégorie de prestation
    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    //Getter, accesseur en lecture de catégorie
    public char getCategorie() {
        return categorie;
    }

    //Calcul du coût de lavage
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][categorie - 'A'];
    }

    //Calcul du coût de séchage
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][categorie - 'A'];
    }

    //Calcul du coût de détachage
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][categorie - 'A'];
    }

    //Calcul du coût total de nettoyage standard
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs);
    }

    //Représentation textuelle standard de la prestation
    @Override
    public String toString() {
        return "Categorie : " + categorie;
    }
    //Chaque sous-classe définira son propre format d'écriture fichier
    public abstract String versFichier();
    }
