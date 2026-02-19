package tp1_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Annuaire annuaire = new Annuaire();

        while (true) {
            System.out.print("Commande (+nom, ?nom, !, .) : ");
            String cmd = sc.nextLine();

            if (cmd.equals(".")) break;

            if (cmd.startsWith("+")) {
                String nom = cmd.substring(1);

                System.out.print("Numero : ");
                int num = sc.nextInt();
                sc.nextLine();
                System.out.print("Adresse : ");
                String adr = sc.nextLine();

                annuaire.ajouter(new Fiche(nom, num, adr));
            } 
            else if (cmd.startsWith("?")) {
                String nom = cmd.substring(1);
                Fiche f = annuaire.rechercher(nom);

                if (f != null) {
                    System.out.println(f);
                } else {
                    System.out.println("Introuvable !");
                }
            } 
            else if (cmd.equals("!")) {
                annuaire.afficherTout();
            } 
            else {
                System.out.println("Commande invalide !");
            }
        }
        sc.close();
    }
   
}
