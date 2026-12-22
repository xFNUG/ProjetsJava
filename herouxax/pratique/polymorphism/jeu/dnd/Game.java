package herouxax.pratique.polymorphism.jeu.dnd;

import java.util.Scanner;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Goblin;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Orc;

public class Game{

    public static void main(String[] args) {
        Scanner cl = new Scanner(System.in);

        //Personnages personnage = new Personnages();
        Goblin gob = new Goblin();
        Orc orc = new Orc();

        char diff;
        String choixPersonnage;

        System.out.println("Choisissez votre personnage > ");
        //CRÉER UN STRING ARRAY QUI RETOURNE LES NOMS DE CHACUN DES PERSONNAGES, 
        // CETTE ARRAY DOIT ÊTRE INDÉPENDANT ET DOIT ÊTRE CAPABLE D'INCORPORER LES NOUVEAUX PERSONNAGES AJOUTER SANS MODIFICATIONS DIRECTE DU CODE ICI
        choixPersonnage = cl.nextLine();
        
        System.out.println("Choisissez votre difficulté (F/M/D) > ");
        diff = cl.next().charAt(0);
        gob.initialise(diff);
        orc.initialise(diff);


    }
}
