package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.Entity;
import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.NPC;

public class Goblin extends NPC {

    public Goblin(int level){
        setLevel(level);
        setHp(8); // ajouter une fonctionnalité qui change la santé selon la difficulté ET le level
        setCreatureType("Goblin");
        setCharacterDescription("Le goblin est rapide et agile");
    }
    
    public void initialise(char diff) {
        difficultyModifier(diff, getCreatureType());
    }
    
    public void attack(Entity target) {
        
    }
}
