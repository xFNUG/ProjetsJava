package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities;

public class NPC extends Entity {
    public static final float MEDIUM_MOD = 1.15f;
    public static final float HARD_MOD = 1.33f;

    public void difficultyModifier(char diff, String creatureType) { // SIMPLIFIER LE MODIFICATEUR, LE MODIFICATEUR EST
                                                                     // PAREIL PEUT IMPORTE LA RACE DE LA CREATURE
        if (diff == 'F' || diff == 'f') {
            setHp(getHp());
            IO.println("TEST");
        } else if (diff == 'M' || diff == 'm') {
            setHp(getHp() * MEDIUM_MOD);
        } else if (diff == 'D' || diff == 'd') {
            setHp(getHp() * HARD_MOD);
            IO.println("TEST");
        }
        IO.println(getCreatureType() + " INITIALISÉ");
        IO.println("Enemy Type : " + getCreatureType() + " Current HP : " + (int) getHp()); // CASTING EXPLICITE
                                                                                            // TEMPORAIRE, CHANGER ASAP
                                                                                            // POUR NE PAS AVOIR
                                                                                            // D'ERREURS DE
                                                                                            // CORRESPONDANCE
    }

    @Override
    public void attack(Entity target) {

    }
}
