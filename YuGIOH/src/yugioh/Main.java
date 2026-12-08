package yugioh;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Joueur joueur1 = new Joueur("Yugi");
        Joueur joueur2 = new Joueur("Kaiba");

        // Creation des 10 cartes
        List<Monstre> cartes = new ArrayList<>();

        cartes.add(new Monstre("Dark Magician", "Magicien", 2500, 2100));
        cartes.add(new Monstre("Summoned Skull", "Demon", 2500, 1200));
        cartes.add(new Monstre("Red-Eyes Black Dragon", "Dragon", 2400, 2000));
        cartes.add(new Monstre("Celtic Guardian", "Guerrier", 1400, 1200));
        cartes.add(new Monstre("Feral Imp", "Demon", 1300, 1400));

        cartes.add(new Monstre("Blue-Eyes White Dragon", "Dragon", 3000, 2500));
        cartes.add(new Monstre("Battle Ox", "Guerrier", 1700, 1000));
        cartes.add(new Monstre("Giant Soldier of Stone", "Roche", 1300, 2000));
        cartes.add(new Monstre("La Jinn", "Demon", 1800, 1000));
        cartes.add(new Monstre("Ryu-Kishin", "Demon", 1000, 500));

        // Melanger les 10 cartes aleatoirement
        Collections.shuffle(cartes);

        // Distribuer 5 cartes a chaque joueur
        for (int i = 0; i < 5; i++) {
            joueur1.ajouterUneCarte(cartes.get(i));
            joueur2.ajouterUneCarte(cartes.get(i + 5));
        }

        Joueur joueurActif;
        Joueur joueurAdverse;

        if (Math.random() < 0.5) {
            joueurActif = joueur1;
            joueurAdverse = joueur2;
        } else {
            joueurActif = joueur2;
            joueurAdverse = joueur1;
        }

        System.out.println("Le premier joueur est : " + joueurActif.getNom());

        while (!joueur1.estVaincu() && !joueur2.estVaincu()) {

            System.out.println("\n================================");
            System.out.println("Tour de " + joueurActif.getNom());
            System.out.println("================================");

            if (joueurActif.getTerrain() == null) {
                joueurActif.invoquerMonstre(sc);
            } else {
                System.out.println("Votre monstre est deja sur le terrain.");
            }

            if (joueurActif.getTerrain() != null &&
                joueurAdverse.getTerrain() != null) {

                System.out.println("Voulez-vous lancer un combat ?");
                System.out.println("1. Oui");
                System.out.println("0. Non");

                int choix = sc.nextInt();

                if (choix == 1) {
                    Combat.lancerCombat(
                        joueurActif,
                        joueurAdverse,
                        joueurActif.getTerrain()
                    );
                }
            }

            System.out.println("\nEtat des terrains :");
            System.out.println(joueur1.getNom() + " : " + joueur1.getTerrain());
            System.out.println(joueur2.getNom() + " : " + joueur2.getTerrain());

            if (joueur1.estVaincu() || joueur2.estVaincu()) {
                break;
            }

            boolean joueur1SansMonstre =
                joueur1.getTerrain() == null && joueur1.getNombreCartes() == 0;

            boolean joueur2SansMonstre =
                joueur2.getTerrain() == null && joueur2.getNombreCartes() == 0;

            if (joueur1SansMonstre || joueur2SansMonstre) {
                break;
            }

            Joueur temporaire = joueurActif;
            joueurActif = joueurAdverse;
            joueurAdverse = temporaire;
        }

        System.out.println("\n================================");

        if (joueur1.estVaincu()) {
            System.out.println("Le gagnant est : " + joueur2.getNom());

        } else if (joueur2.estVaincu()) {
            System.out.println("Le gagnant est : " + joueur1.getNom());
} else if (joueur1.getTerrain() == null &&
                   joueur1.getNombreCartes() == 0 &&
                   joueur2.getTerrain() == null &&
                   joueur2.getNombreCartes() == 0) {

            System.out.println("Match nul !");

        } else if (joueur1.getTerrain() == null &&
                   joueur1.getNombreCartes() == 0) {

            System.out.println("Yugi n'a plus de monstres !");
            System.out.println("Le gagnant est : " + joueur2.getNom());

        } else if (joueur2.getTerrain() == null &&
                   joueur2.getNombreCartes() == 0) {

            System.out.println("Kaiba n'a plus de monstres !");
            System.out.println("Le gagnant est : " + joueur1.getNom());
        }

        System.out.println("================================");

        sc.close();
    }
}