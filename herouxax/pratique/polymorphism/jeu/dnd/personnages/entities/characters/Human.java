package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.characters;

import herouxax.pratique.polymorphism.jeu.dnd.personnages.entities.Entity;

public class Human extends Entity{

    public Human(int level){
        setLevel(level);
        setHp(12); // ajouter une fonctionnalité qui change la santé selon la difficulté ET le level
        setCreatureType("Humain");
        setCharacterDescription("L'humain possède une forte armure et une bonne capacité de frappe. ");
    }
    public void attack(Entity target) {
        
    }
}
