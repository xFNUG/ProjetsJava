package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.NPC;

public class Goblin extends NPC {

    public void initialise(char diff) {
        //NPC npc = new NPC();
        this.setHp(8);
        this.setCreatureType("Goblin");
        this.difficultyModifier(diff, this.getCreatureType());
        IO.println("GOBLIN INITIALISÉ");
        IO.println("Enemy Type : " + this.getCreatureType() + " Current HP : " + this.getHp());
    }
}
