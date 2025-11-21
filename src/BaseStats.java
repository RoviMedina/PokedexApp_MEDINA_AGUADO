public class BaseStats {
    private int hp;
    private int attack;
    private int defense;
    private int speed;


    //constructors
    public BaseStats(int hp, int attack, int defense, int speed){
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }


    //getters
    public int getHp(){
        return hp;
    }

    public int getAttack(){
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }


    //setters
    public void setHp(int hp){
        this.hp = hp;
    }

    public void setAttack(int attack){
        this.attack = attack;
    }

    public void setDefense(int defense){
        this.defense = defense;
    }

    public void setSpeed(int speed){
        this.speed = speed;
    }

}
