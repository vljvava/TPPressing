/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author vljva
 */
public class Depot {

    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateRetrait;

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateRetrait = null;
    }

    @Override
    public String toString() {
        String depot = "Numero du depot : " + num + ", La prestation est " + prest + ", Le prix est de " + prix + " €";
        return depot;
    }

    //Enregistrement date et heure du retrait effectif du vêtement
    public void retirer() {
        this.dateRetrait = LocalDateTime.now();
        System.out.println("Retrait enregistré le : " + this.dateRetrait);
    }

    public String versFichier() {
        String ligne = num + ":" + dateD;
        if (dateRetrait != null) {
            ligne += ":" + dateRetrait;
        }
        ligne += System.lineSeparator() + client.versFichier()
              + System.lineSeparator() + prest.versFichier() + ":" + prix;
        return ligne;
    }

    public int getNumero() {
        return num;
    }

    public Client getClient() {
        return client;
    }

    public LocalDateTime getDateRetrait() {
        return dateRetrait;
    }

    public Prestation getPrest() {
        return prest;
    }
}
//La classe depot permet de classer tous les clients suivant un ordre précis