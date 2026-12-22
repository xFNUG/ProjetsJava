package herouxax.pratique.polymorphism.jeu.dnd;

import java.util.Scanner;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.Entity;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Goblin;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Orc;

public class Game {

    public static void main(String[] args) {
        Scanner cl = new Scanner(System.in);

        // Personnages personnage = new Personnages();
        Entity ent = new Entity();
        Goblin gob = new Goblin();
        Orc orc = new Orc();

        char diff;
        String choixPersonnage;

        System.out.println("Choisissez votre personnage > ");
        // CRÉER UN STRING ARRAY QUI RETOURNE LES NOMS DE CHACUN DES PERSONNAGES,
        // CETTE ARRAY DOIT ÊTRE INDÉPENDANT ET DOIT ÊTRE CAPABLE D'INCORPORER LES
        // NOUVEAUX PERSONNAGES AJOUTER SANS MODIFICATIONS DIRECTE DU CODE ICI
        choixPersonnage = cl.nextLine();

        System.out.println("Choisissez votre difficulté (F/M/D) > ");
        diff = cl.next().charAt(0);
        gob.initialise(diff);
        orc.initialise(diff);

        System.out.println();

        jouerPartie(cl, gob);
    }

    public static void jouerPartie(Scanner cl, Goblin gob) {
        char choix;
        int currentHP = gob.getHp();
        int damage = 5;
        int heal = 10;

        gob.getCreatureType();
        do {
            System.out.println("Choisissez un attaque (1) attack de base (2) Special attack (3) Heal (4) Prepare dodge");
            choix = cl.next().charAt(0);
            switch (choix) {
                case '1':
                    currentHP -= damage;
                    gob.setHp(currentHP);
                    IO.print("Le " + gob.getCreatureType() + " a maintenant " + gob.getHp() + " HP\n");
                    break;
                case '2':
                    currentHP = gob.getHp() - damage * 2;
                    gob.setHp(currentHP);
                    IO.print("Le " + gob.getCreatureType() + " a maintenant " + gob.getHp() + " HP\n");
                    break;
                case '3':
                    currentHP = gob.getHp() + heal;
                    gob.setHp(currentHP);
                    IO.print("Le " + gob.getCreatureType() + " a maintenant " + gob.getHp() + " HP\n");
                    break;
                case '4':
                    break;
            }

        } while (gob.getHp() > 1);
    }

    public static int calculHP(int choix, int currentHP, String enemieName) {

        int damage = 10;
        int heal = 5;

        // Calcul des dégats
        if (choix == 1) {
            currentHP -= damage;
        }

        // calcul des soins
        else if (choix == 2) {
            currentHP += heal;
        }

        IO.print("Le " + enemieName + " a " + currentHP + " HP");
        return currentHP;
    }
}

/*
 * int choix;
 * 
 * do{
 * 
 * 
 * 
 * System.out.
 * print("\nQuel action tu va prendre contre le monstre\nDamage -> 1 \nHeal -> 2\nQuitter -> 3\n> "
 * );
 * 
 * choix = cl.nextInt();
 * 
 * if (choix == 1 || choix == 2) {
 * calculHP(choix, gob.getHp(), "goblin");
 * }
 * 
 * 
 * IO.print("");
 * 
 * 
 * 
 * 
 * }while (gob.getHp() >= 0 && choix != 3);
 * 
 * 
 * }
 * 
 * 
 * /**
 * Fonction qui calcule les damage/heal sur le HP bar de un enemie et return
 * cette valeur int
 * 
 * @param choix decision du joueur
 * 
 * @param currentHP
 * 
 * @param enemieName
 * 
 * @return
 */
/*
 * 
 * public static int calculHP(int choix, int currentHP, String enemieName){
 * 
 * int damage = 10;
 * int heal = 5;
 * 
 * 
 * // Calcul des dégats
 * if (choix == 1) {
 * currentHP -= damage;
 * }
 * 
 * 
 * // calcul des soins
 * else if (choix == 2) {
 * currentHP += heal;
 * }
 * 
 * IO.print("Le "+ enemieName + " a "+currentHP+" HP");
 * return currentHP;
 * }
 * 
 * 
 * 
 * }
 */