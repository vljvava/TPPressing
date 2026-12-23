/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

/**
 *
 * @author vljva
 */
public class Client {

    //Attributs, données du client
    private String nom;
    private String tel;
    private String email;

    //Constructeurs, initialisation objets Client
    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
        this.email = null;
    }

    public Client(String nom, String tel, String email) {
        this(nom, tel);
        this.email = email;
    }

    //Méthode, représentation textuelle de l'objet
    @Override
    public String toString() {
        String infos = "Nom : " + nom + ", tel : " + tel + ", email : " + email;
        return infos;
    }

    //Comparaison pour classement alphabétique (nom puis téléphone)
    public boolean placerApres(Client autre) {
        int comparaisonNom = this.nom.compareTo(autre.nom);

        if (comparaisonNom > 0) {
            return true;
        } else if (comparaisonNom == 0) {
            return this.tel.compareTo(autre.tel) > 0;
        } else {
            return false;
        }
    }

    //Formatage pour enregistrement en fichier texte
    public String versFichier() {
        if (email == null) {
            return nom + " : " + tel;
        } else {
            return nom + " : " + tel + " : " + email;
        }
    }

    public String versFichier2() {
        return nom + ":" + tel;
    }

    //Getters, accesseurs en lecture
    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }
}
