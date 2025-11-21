import java.util.ArrayList;

public class Pokemon {
    private int pokedexNumber;
    private String name;
    private String type1;
    private String type2;
    private int baseLevel;
    private int evolvesFrom;
    private int evolvesTo;
    private int evolutionLevel;
    private BaseStats baseStat;
    private Moves[] moveSet = new Moves[4];



    //constructors
    public Pokemon(int pokedexNumber, String name, String type1, String type2, int baseLevel, int evolvesFrom, int evolvesTo, int evolutionLevel, BaseStats baseStat, Moves[] moveSet){
        this.pokedexNumber = pokedexNumber;
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
        this.baseLevel = baseLevel;
        this.evolvesFrom = evolvesFrom;
        this.evolvesTo = evolvesTo;
        this.evolutionLevel = evolutionLevel;
        this.baseStat = baseStat;
        this.moveSet = moveSet;
    }


    //getters
    public int getPokedexNumber(){
        return pokedexNumber;
    }

    public String getName(){
        return name;
    }

    public String getType1(){
        return type1;
    }

    public String getType2(){
        return type2;
    }

    public int getBaseLevel(){
        return baseLevel;
    }

    public int getEvolvesFrom(){
        return evolvesFrom;
    }

    public int getEvolvesTo(){
        return evolvesTo;
    }

    public int getEvolutionLevel(){
        return  evolutionLevel;
    }

    public BaseStats getBaseStat(){
        return baseStat;
    }

    public Moves[] getMoveSet(){
        return moveSet;
    }


    //setters
    public void setPokedexNumber(int pokedexNumber) {
        this.pokedexNumber = pokedexNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType1(String type1) {
        this.type1 = type1;
    }

    public void setType2(String type2) {
        this.type2 = type2;
    }

    public void setBaseLevel(int baseLevel) {
        this.baseLevel = baseLevel;
    }

    public void setEvolvesTo(int evolvesTo) {
        this.evolvesTo = evolvesTo;
    }

    public void setEvolvesFrom(int evolvesFrom) {
        this.evolvesFrom = evolvesFrom;
    }

    public void setEvolutionLevel(int evolutionLevel) {
        this.evolutionLevel = evolutionLevel;
    }

    public void setBaseStat(BaseStats baseStat) {
        this.baseStat = baseStat;
    }

    public void setMoveSet(Moves[] moveSet) {
        this.moveSet = moveSet;
    }


    //methods
    public void cry(){
        System.out.println(name + " used cry!");
    }

    public void pokeDisplay(){
        System.out.println("Pokedex number: " + pokedexNumber);
        System.out.println("Name: " + name);
        System.out.println("Type 1: " + type1);
        System.out.println("Type 2: "  + type2);
        System.out.println("Base level: " + baseLevel);
        System.out.println("Evolves from: " + evolvesFrom);
        System.out.println("Evolves to: " + evolvesTo);
        System.out.println("Evolution level: " + evolutionLevel);
        if (baseStat != null){
            System.out.println("Base Stats: ");
            System.out.println("HP: " + baseStat.getHp());
            System.out.println("Attack: " + baseStat.getAttack());
            System.out.println("Defense: " + baseStat.getDefense());
            System.out.println("Speed: " + baseStat.getSpeed());
        }
        else{
            System.out.println("No base stats recorded");
        }
        System.out.println("Move Set: ");
        if (moveSet != null && moveSet.length > 0){
            for (int i = 0; i < moveSet.length; i++) {
                if (moveSet[i] != null) {
                    System.out.println("Move " + (i + 1) + ": " + moveSet[i].getMoveName());
                }
            }
        } else {
            System.out.println("No moves learned");
        }
        System.out.println("--------------------------------------------");
    }




}
