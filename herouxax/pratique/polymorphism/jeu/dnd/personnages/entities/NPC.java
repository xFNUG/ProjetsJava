package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities;

public class NPC extends Entity{
    public static final float MEDIUM_MOD = 1.15f;
    public static final float HARD_MOD = 1.33f;
    

public void difficultyModifier(char diff, String creatureType){
        int hp;
        Entity ent = new Entity();

        if(diff == 'F' || diff == 'f'){
            if(creatureType == "Goblin"){
                hp = this.getHp();
                this.setHp(hp);
                //this.hp = hp;
                IO.println("TEST");
            }
            else if(creatureType == "Orc"){
                hp = this.getHp();
                this.setHp(hp);
                //this.hp = hp;
            }
        }
        else if(diff == 'M' || diff == 'm'){
            if(creatureType == "Goblin"){
                hp = this.getHp();
                hp *= MEDIUM_MOD;

                this.setHp(hp);
                //this.hp = hp;
            }
            else if(creatureType == "Orc"){
                hp = this.getHp();
                hp *= MEDIUM_MOD;

                this.setHp(hp);
                //this.hp = hp;
            }
        }
        else if(diff == 'D' || diff == 'd'){
            if(creatureType == "Goblin"){
                hp = this.getHp();
                hp *= HARD_MOD;
                IO.println("TEST");

                this.setHp(hp);
                //this.hp = hp;
            }
            else if(creatureType == "Orc"){
                hp = this.getHp();
                hp *= HARD_MOD;

                this.setHp(hp);
                //this.hp = hp;
            }
        }
    }
}
