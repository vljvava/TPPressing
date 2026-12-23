/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp_pressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.time.LocalDate;

/**
 *
 * @author vljva
 */
//Gestion globale de l'établissement de pressing
public class Etablissement {

    //Attributs, infos et structures de données
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    
    //Limites de capacité et noms des fichiers
    private static final int MAX_CLIENTS = 50;
    private static final int MAX_DEPOTS = 100;
    private static final String FICH_CLIENTS = "Fichier Clients.txt";
    private static final String FICH_DEPOTS = "Fichier Depots.txt";

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;

        this.nbreClients = 0;
        this.nbreDepots = 0;

        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    public void afficher() {
        System.out.println("Etablissement : " + nom);

        String[] traitements = {"Lavage : ", "Sechage : ", "Detachage : ", "Repassage : "};
        System.out.println("Tarifs :");
        System.out.println("            A     B     C");
        for (int i = 0; i < tabTarifs.length; i++) {
            System.out.print(traitements[i]);
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + "  ");
            }
            System.out.println();
        }

        System.out.println("Clients (" + nbreClients + ") :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }

        System.out.println("Depots (" + nbreDepots + ") :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }
    }

    public Client ajouter(String nom, String tel) {
        return ajouter(nom, tel, null);
    }

    //Ajout d'un client en maintenant tableau trié alphabétiquement
    public Client ajouter(String nom, String tel, String email) {
        if (this.nbreClients >= MAX_CLIENTS) {
            System.out.println("Erreur : L'établissement est complet !");
            return null;
        }
        Client nouveauClient = new Client(nom, tel, email);
        int position = 0;
        while (position < this.nbreClients && !nouveauClient.placerApres(this.tabClients[position])) {
            position++;
        } 
        for (int i = this.nbreClients; i > position; i--) {
            this.tabClients[i] = this.tabClients[i - 1];
        }
        this.tabClients[position] = nouveauClient;
        this.nbreClients++;
        return nouveauClient;
    }

    //Recherche d'un client par nom et téléphone
    public Client rechercher(String nom, String tel) {
        Client cible = new Client(nom, tel);

        for (int i = 0; i < nbreClients; i++) {
            if (!tabClients[i].placerApres(cible) && !cible.placerApres(tabClients[i])) {
                return tabClients[i];
            }
        }
        return null;
    }

    //Enregistrement dépôt Express
    public double ajouter(Client client, char categorie, boolean repassage) {
        PrestationExpress prest = new PrestationExpress(categorie, repassage);
        return ajouterDepot(client, prest);
    }

    public double ajouter(Client client, char categorie) {
        PrestationStandard prest = new PrestationStandard(categorie);
        return ajouterDepot(client, prest);
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        PrestationIntensive prest = new PrestationIntensive(categorie, typeTache);
        return ajouterDepot(client, prest);
    }

    //Méthode privée pour enregistrer dépôt dans tableau sans répéter le code
    private double ajouterDepot(Client client, Prestation prest) {
        if (nbreDepots >= MAX_DEPOTS) {
            System.out.println("Impossible : le nombre maximum de dépôts est atteint.");
            return -1;
        }

        double prix = prest.nettoyage(tabTarifs);
        Depot nouveau = new Depot(nbreDepots + 1, client, prest, prix, LocalDateTime.now());

        tabDepots[nbreDepots] = nouveau;
        nbreDepots++;

        return prix;
    }

    public void deposer() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez le nom du client : ");
        String nom = scanner.nextLine();
        System.out.print("Entrez le numéro de téléphone du client : ");
        String tel = scanner.nextLine();

        // Recherche si le client existe déjà, sinon on l'ajoute
        Client client = rechercher(nom, tel); // ou ta méthode existante
        if (client == null) {
            System.out.print("Client inconnu. Entrez son email (ou laissez vide) : ");
            String email = scanner.nextLine();
            client = ajouter(nom, tel, email); // Utilise ta méthode d'ajout de client
            System.out.println("Nouveau client ajouté !");
        }

        // Logique de choix de prestation (selon ton modèle de classes)
        System.out.println("Choisissez la prestation (ex: Catégorie A, B, C...) :");
        // Exemple simplifié basé sur ton code précédent :
        Prestation prest = choisirPrestation(); // Méthode de sélection de prestation

        // Appel de ta méthode privée d'enregistrement
        double prix = ajouterDepot(client, prest);
        if (prix != -1) {
            System.out.print("Dépôt enregistré avec succès pour un montant de " + prix + " \u20AC");
        }
    }

    public Prestation choisirPrestation() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choisissez le type de prestation :");
        System.out.println("1. Standard");
        System.out.println("2. Express");
        System.out.println("3. Intensive");
        int choix = scanner.nextInt();
        scanner.nextLine(); // Vider le buffer

        System.out.print("Entrez la catégorie du vêtement (A, B ou C) : ");
        char categorie = scanner.nextLine().toUpperCase().charAt(0);

        if (choix == 1) {
            return new PrestationStandard(categorie);
        } else if (choix == 2) {
            System.out.print("Repassage requis ? (true / false) : ");
            boolean repassage = scanner.nextBoolean();
            return new PrestationExpress(categorie, repassage);
        } else {
            System.out.print("Entrez le type de tâche (1: sueur, 2: vin, 3: graisse, 4: encre) : ");
            int typeTache = scanner.nextInt();
            return new PrestationIntensive(categorie, typeTache);
        }
    }

    public void retirer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le nom du client : ");
        String nom = scanner.nextLine();
        System.out.print("Entrez le numéro de téléphone du client : ");
        String tel = scanner.nextLine();

        System.out.println("--- Liste des dépôts en cours pour " + nom + " ---");
        for (int i = 0; i < nbreDepots; i++) {
            // On cherche les dépôts du client qui n'ont pas encore été retirés
            if (tabDepots[i].getClient().getNom().equalsIgnoreCase(nom)
                    && tabDepots[i].getClient().getTel().equals(tel)
                    && tabDepots[i].getDateRetrait() == null) {

                System.out.println("Dépôt n°" + tabDepots[i].getNumero() + " : " + tabDepots[i].getPrest());

                System.out.print("Voulez-vous retirer ce vêtement ? (o/n) : ");
                String choix = scanner.nextLine();
                if (choix.equalsIgnoreCase("o")) {
                    tabDepots[i].retirer();
                }
            }
        }
    }
    
    //Sauvegarde clients dans fichier texte
    public void versFichierClients() throws IOException {
        FileWriter fich = new FileWriter(FICH_CLIENTS);   //Ouverture d'un fichier en écriture
        for (int i = 0; i < nbreClients; i++) {
            Client c = tabClients[i];
            String ligne = c.versFichier();
            fich.write(ligne + System.lineSeparator());  //Ecriture dans le fichier et Passage à la ligne pour lineSeperator
        }
        fich.close();
    }

    //Chargement clients depuis fichier texte
    public void depuisFichierClients() throws FileNotFoundException, IOException {
        FileReader fich = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fich);
        nbreClients = 0;
        String ligne = br.readLine();   //Lire une ligne du fichier
        Client c;
        while (ligne != null) {
            String[] tab = ligne.split(":");
            if (tab.length == 2) {
                c = new Client(tab[0], tab[1]);
            } else {
                c = new Client(tab[0], tab[1], tab[2]);
                tabClients[nbreClients] = c;
                nbreClients++;
                ligne = br.readLine();
            }
            fich.close();    //Fermer le fichier
        }
    }

    //auvegarde dépôts dans fichier texte
    public void versFichierDepots() throws IOException {
        FileWriter fich = new FileWriter(FICH_DEPOTS); //Ne pas oublier de import classe et throws
        for (int i = 0; i < nbreDepots; i++) {
            fich.write(tabDepots[i].versFichier() + System.lineSeparator());
        }
        fich.close();
    }

    //Affichage dépôts effectués à date spécifique
    public void lister(LocalDate dateD) {
        System.out.println("--- Dépôts du " + dateD + " ---");
        for (int i = 0; i < nbreDepots; i++) {
            // On compare la date du dépôt (sans l'heure) avec la date recherchée
            if (tabDepots[i].getDateRetrait() != null && tabDepots[i].getDateRetrait().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i]);
            }
        }
    }

    //Affichage dépôts d'un client spécifique entre deux dates
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        System.out.println("--- Dépôts de " + nom + " entre le " + dateDeb + " et le " + dateFin + " ---");
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            boolean bonClient = d.getClient().getNom().equalsIgnoreCase(nom) && d.getClient().getTel().equals(tel);
            
            if (bonClient && d.getDateRetrait() != null) {
                LocalDate dateDepot = d.getDateRetrait().toLocalDate();
                // Vérifie si la date est comprise entre dateDeb et dateFin (inclusivement)
                if (!dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin)) {
                    System.out.println(d);
                }
            }
        }
    }
}
