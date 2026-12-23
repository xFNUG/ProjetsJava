package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.Entity;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.NPC;

public class Orc extends NPC {

    public Orc(int level){
        setLevel(level);
        setHp(16); // ajouter une fonctionnalité qui change la santé selon la difficulté ET le level
        setCreatureType("Orc");
        setCharacterDescription("L'orc frappe fort ");
    }

    public void initialise(char diff) {
        difficultyModifier(diff, getCreatureType());
    }

    public void attack(Entity target) {
        
    }
}
