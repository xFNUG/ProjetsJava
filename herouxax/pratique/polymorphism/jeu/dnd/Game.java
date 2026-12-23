package herouxax.pratique.polymorphism.jeu.dnd;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.Entity;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.NPC;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Goblin;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Human;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Orc;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters.Tiefling;

public class Game {
    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        String nf = "Save.txt";

        Scanner cl = new Scanner(System.in);


        // Personnages personnage = new Personnages();
        // NPC npc = new NPC();
        // Entity ent = new Entity();
        Goblin gob = new Goblin(1);
        Orc orc = new Orc(1);
        Human hum = new Human(1);
        Tiefling tief = new Tiefling(1);

        NPC[] npcs = { gob, orc };
        Entity[] ents = { hum, tief, gob, orc };

        char diff;
        char choix;

        System.out.println("Choisissez votre personnage > ");
        for (int i = 0; i < ents.length; i++) {
            IO.println(i + 1 +") > " + ents[i].getCreatureType());
        }
        // CRÉER UN STRING ARRAY QUI RETOURNE LES NOMS DE CHACUN DES PERSONNAGES,
        // CETTE ARRAY DOIT ÊTRE INDÉPENDANT ET DOIT ÊTRE CAPABLE D'INCORPORER LES
        // NOUVEAUX PERSONNAGES AJOUTER SANS MODIFICATIONS DIRECTE DU CODE ICI
        choix = cl.next().charAt(0);

        System.out.print("Choisissez votre difficulté (F/M/D) > ");
        diff = cl.next().charAt(0);

        gob.initialise(diff); // AJOUTER L'INITIALISATION DE LA SANTÉ ET DES STATS AU DÉBUT. SINON IL RISQUE
                              // D'AVOIR CONFLIT AVEC LES STATS DES OBJETS PERSONNAGES
        orc.initialise(diff);

        jouerPartie(cl, npcs);
    }

    public static void jouerPartie(Scanner cl, NPC[] npc) {
        char choix;
        int damage = 5;
        int heal = 10;
        //float currentHP;

        // currentHP = npc[].getHp();
        for (NPC npcList : npc) {
            do {
                System.out.print(
                        "Choisissez un attaque (1) attack de base (2) Special attack (3) Heal (4) Prepare dodge >");
                choix = cl.next().charAt(0);
                switch (choix) {
                    case '1':
                        npcList.setHp(npcList.getHp() - damage);
                        //npcList.setHp(currentHP);
                        IO.print("Le " + npcList.getCreatureType() + " a maintenant " + (int)npcList.getHp() + " HP\n");
                        break;
                    case '2':
                        npcList.setHp(npcList.getHp() - (damage * 2));
                        //npcList.setHp(currentHP);
                        IO.print("Le " + npcList.getCreatureType() + " a maintenant " + (int)npcList.getHp() + " HP\n");
                        break;
                    case '3':
                        npcList.setHp(npcList.getHp() + heal);
                        //npcList.setHp(currentHP);
                        IO.print("Le " + npcList.getCreatureType() + " a maintenant " + (int)npcList.getHp() + " HP\n");
                        break;
                    case '4':
                        break;
                }

            } while (npcList.getHp() > 1);
        }
    }
}