import java.util.ArrayList;

public class Trainers
{
    private int trainerID;
    private String name;
    private String birthdate;
    private String sex;
    private String hometown;
    private String desc;
    private int money;
    private ArrayList<Items> itemsBought = new ArrayList<>();
    private Pokemon[] lineup = new Pokemon[6];
    private ArrayList<Pokemon> storage = new ArrayList<>();



    //constructors
    public Trainers(int trainerID, String name, String birthdate, String sex, String hometown, String desc, int money){
        this.trainerID = trainerID;
        this.name = name;
        this.birthdate = birthdate;
        this.sex = sex;
        this.hometown = hometown;
        this.desc = desc;
        this.money = money;
    }

    public Trainers(int trainerID, String name, String birthdate, String sex, String hometown, String desc, int money, ArrayList<Items> itemsBought, Pokemon[] lineup, ArrayList<Pokemon> storage){
        this.trainerID = trainerID;
        this.name = name;
        this.birthdate = birthdate;
        this.sex = sex;
        this.hometown = hometown;
        this.desc = desc;
        this.money = money;
        this.itemsBought = itemsBought;
        this.lineup = lineup;
        this.storage = storage;
    }


    //getters
    public int getTrainerID() {
        return trainerID;
    }

    public String getName() {
        return name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public String getSex() {
        return sex;
    }

    public String getHometown() {
        return hometown;
    }

    public String getDesc() {
        return desc;
    }

    public int getMoney() {
        return money;
    }

    public ArrayList<Items> getItemsBought() {
        return itemsBought;
    }

    public Pokemon[] getLineup() {
        return lineup;
    }

    public ArrayList<Pokemon> getStorage() { return storage; }

    //setters
    public void setTrainerID(int trainerID) {
        this.trainerID = trainerID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setHometown(String hometown) {
        this.hometown = hometown;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public void setItemsBought(ArrayList<Items> itemsBought) {
        this.itemsBought = itemsBought;
    }

    public void setLineup(Pokemon[] lineup) {
        this.lineup = lineup;
    }

    public void setStorage(ArrayList<Pokemon> storage) { this.storage = storage; }

    //methods
    public void viewTrainers(){
        System.out.printf("%-10d %-10s %-15s %-8s %-15s %-100s %-15d\n", trainerID, name, birthdate, sex, hometown, desc, money);
    }
}
