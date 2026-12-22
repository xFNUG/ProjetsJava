package herouxax.pratique.polymorphism.jeu.dnd.personnages.entities;

public class Entity {
    private int hp;
    private int armor;
    private int level;
    private String creatureType;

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
    
    void go(){

    }

    public Entity(){
        
    }

    public int getHp() {

        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getCreatureType() {
        return creatureType;
    }

    public void setCreatureType(String creatureType) {
        this.creatureType = creatureType;
    }

    public int getLevel(){

        return level;
    }
    public void setLevel(int level){
        this.level = level;
    }

    public static int[] generateEnemy(){
        
        return new int[0];
    }

    public int calculHP(int choix, int currentHP, String creatureType){
        
        
        int damage = 10;
        int heal = 5;


        // Calcul des dégats
        if (choix == 1) {
            //this.getCreatureType();
            this.setHp(-damage);
        }


        // calcul des soins
        else if (choix == 2) {
            //this.getCreatureType();
            this.setHp(-damage);
        }

        IO.print("Le "+ creatureType + " a "+currentHP+" HP");
        return currentHP;
    }
}
