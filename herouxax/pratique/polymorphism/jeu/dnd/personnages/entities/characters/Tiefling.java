package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.Entity;

public class Tiefling extends Entity{

    
    public Tiefling(int level){
        setLevel(level);
        setHp(15); // ajouter une fonctionnalité qui change la santé selon la difficulté ET le level
        setCreatureType("Tiefling");
        setCharacterDescription("Le tiefling possède des attacks de feu et une résistance à cette élément. ");
    }

    @Override
    public void attack(Entity target) {
        
    }
}
