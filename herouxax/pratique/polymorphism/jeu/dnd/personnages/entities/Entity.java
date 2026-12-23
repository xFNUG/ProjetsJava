package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities;

public abstract class Entity {
    private float hp;
    private int armor;
    private int level;
    private String creatureType;
    private String characterDescription;

    //Scratch ou garder?
    private int[] stats = new int[]{};
    private int str;
    private int dex;
    private int con;
    private int intel;
    private int wis;
    private int cha;

    //public Ennemi(int hp, String enemyType){
    //    this.hp = hp;
    //    this.enemyType = enemyType;
    //}

    public Entity(){
        
    }

    public abstract void attack(Entity target);

    public float getHp() {

        return hp;
    }

    public void setHp(float hp) {
        this.hp = hp;
    }

     public int getLevel(){

        return level;
    }
    public void setLevel(int level){
        this.level = level;
    }

    public String getCreatureType() {
        return creatureType;
    }

    public void setCreatureType(String creatureType) {
        this.creatureType = creatureType;
    }

    public String getCharacterDescription(){

        return characterDescription;
    }

    public void setCharacterDescription(String characterDescription){
        this.characterDescription = characterDescription;
    }

    public static int[] generateEnemy(){
        
        return new int[0];
    }
}
