package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.NPC;

public class Orc extends NPC {

    public void initialise(char diff) {

        this.setHp(16);
        this.setCreatureType("Orc");
        this.difficultyModifier(diff, this.getCreatureType());
        IO.println("ORC INITIALISÉ");
        IO.println("Enemy Type : " + getCreatureType() + " Current HP : " + getHp());
    }
}
