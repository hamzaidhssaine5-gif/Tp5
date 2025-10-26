package test;

import java.util.Scanner;
import entities.*;

public class TestBibliotheque {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nombre maximum de documents dans la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine();

        Bibliotheque biblio = new Bibliotheque(n);

        biblio.ajouter(new Document("Document 1"));
        biblio.ajouter(new Livre("Livre 1", "Auteur 1"));

        int choix;
        do {
            System.out.println("\nMenu :");
            System.out.println("1 - Ajouter un document");
            System.out.println("2 - Afficher tous les documents");
            System.out.println("3 - Supprimer un document");
            System.out.println("4 - Chercher un document par numéro d'enregistrement");
            System.out.println("5 - Afficher les auteurs");
            System.out.println("0 - Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine(); // consommer \n

            switch (choix) {
                case 1:
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();
                    System.out.print("Est-ce un livre avec auteur ? (oui/non) : ");
                    String rep = sc.nextLine();
                    if (rep.equalsIgnoreCase("oui")) {
                        System.out.print("Auteur : ");
                        String auteur = sc.nextLine();
                        biblio.ajouter(new Livre(titre, auteur));
                    } else {
                        biblio.ajouter(new Document(titre));
                    }
                    break;

                case 2:
                    biblio.afficherDocuments();
                    break;

                case 3:
                    System.out.print("Numéro d'enregistrement du document à supprimer : ");
                    int numSuppr = sc.nextInt();
                    Document dSuppr = biblio.document(numSuppr);
                    if (dSuppr != null && biblio.supprimer(dSuppr)) {
                        System.out.println("Document supprimé.");
                    } else {
                        System.out.println("Document non trouvé.");
                    }
                    break;

                case 4:
                    System.out.print("Numéro d'enregistrement : ");
                    int numCherche = sc.nextInt();
                    Document doc = biblio.document(numCherche);
                    if (doc != null) {
                        System.out.println(doc);
                    } else {
                        System.out.println("Document non trouvé.");
                    }
                    break;

                case 5:
                    biblio.afficherAuteurs();
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        sc.close();
    }
}
