/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp_pressing;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Vanessa BREDEKA 
 * Anaelle BRIOT 
 * Groupe F 
 * Rôle programme : gérer les dépôts de vêtement des clients et de calculer le prix des prestations
 * Date : 16/11/2026
 *
 * @author vljva
 */
public class TP_Pressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //Vérif classe Client et ses constructeurs
        Client client1 = new Client("Vanessa", "0605040201");
        Client client2 = new Client("Anaelle", "0708091011", "anaelle@mail.com");
        System.out.println(client1);
        System.out.println(client2);

        //Vérif hiérarchie des Prestations
        PrestationExpress p2 = new PrestationExpress('B', true);
        PrestationStandard p3 = new PrestationStandard('C');
        PrestationIntensive p4 = new PrestationIntensive('A', 2);
        System.out.println(p2 + "\n" + p3 + "\n" + p4);

        //Vérif classe Depot et des dates
        Depot d1 = new Depot(1, client1, p2, 15.0, LocalDateTime.now());
        Depot d2 = new Depot(2, client2, p2, 15.0, LocalDateTime.now());
        System.out.println(d1);
        System.out.println(d2);

        //Initialisation grille tarifaire
        double[][] tarifs = {
            {8.0, 12.0, 14.0},
            {4.20, 4.0, 4.40},
            {4.50, 3.0, 5.25},
            {5.0, 5.0, 8.0}
        };
        Etablissement pressing = new Etablissement("Pressing", tarifs);

        //Ajout et tri automatique des clients
        Client c1 = pressing.ajouter("Vanessa", "0605040201");
        Client c2 = pressing.ajouter("Anaelle", "0708091011", "anaelle@mail.com");
        pressing.ajouter("Anaelle", "0611223344");

        //Vérif recherches de clients
        System.out.println("Recherche existante : " + pressing.rechercher("Anaelle", "0708091011"));
        System.out.println("Recherche inexistante : " + pressing.rechercher("Inconnu", "0000000000"));

        //Calculs de prix et enregistrement des différents types de prestations
        System.out.println("Prix Express : " + pressing.ajouter(c1, 'A', true) + " €");
        System.out.println("Prix Standard : " + pressing.ajouter(c2, 'B') + " €");
        System.out.println("Prix Intensive : " + pressing.ajouter(c2, 'C', 2) + " €");

        pressing.afficher();
        
        Scanner scanner = new Scanner(System.in);
        int choix = -1;
        
        while (choix != 0) {
            System.out.println("\n=== MENU INTERACTIF DU PRESSING ===");
            System.out.println("1. Déposer un vêtement");
            System.out.println("2. Retirer un vêtement");
            System.out.println("3. Lister les dépôts d'une date donnée");
            System.out.println("4. Lister les dépôts d'un client entre deux dates");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                scanner.nextLine(); // Vide la ligne
            } else {
                System.out.println("Veuillez entrer un chiffre valide.");
                scanner.nextLine();
                continue;
            }
            
            //Traitement choix utilisateur
            switch (choix) {
                case 1 -> pressing.deposer();

                case 2 -> pressing.retirer(); // Ou retirerVetement() selon le nom choisi dans ton Etablissement

                case 3 -> {
                    System.out.print("Entrez la date (format AAAA-MM-JJ, ex: 2026-11-25) : ");
                    try {
                        LocalDate dateRecherchee = LocalDate.parse(scanner.nextLine());
                        pressing.lister(dateRecherchee);
                    } catch (Exception e) {
                        System.out.println("Format de date invalide. Utilisez AAAA-MM-JJ.");
                    }
                }

                case 4 -> {
                    System.out.print("Nom du client : ");
                    String nom = scanner.nextLine();
                    System.out.print("Téléphone du client : ");
                    String tel = scanner.nextLine();
                    try {
                        System.out.print("Date de début (AAAA-MM-JJ) : ");
                        LocalDate dateDeb = LocalDate.parse(scanner.nextLine());
                        System.out.print("Date de fin (AAAA-MM-JJ) : ");
                        LocalDate dateFin = LocalDate.parse(scanner.nextLine());
                        pressing.lister(nom, tel, dateDeb, dateFin);
                    } catch (Exception e) {
                        System.out.println("Format de date invalide. Utilisez AAAA-MM-JJ.");
                    }
                }

                case 0 -> System.out.println("Fin du programme.");

                default -> System.out.println("Choix invalide, réessayez.");
            }
        }
    }
}