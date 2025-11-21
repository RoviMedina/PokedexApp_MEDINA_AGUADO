public class Items
{
    private String itemName;
    private String itemCategory;
    private String itemDesc;
    private String itemEffect;
    private int buyPrice;
    private int sellPrice;
    private int quantity;


    //constructors
    public Items(String itemName, String itemCategory, String itemDesc, String itemEffect, int buyPrice, int sellPrice){
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.itemDesc = itemDesc;
        this.itemEffect = itemEffect;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }

    public Items(String itemName, String itemCategory, String itemDesc, String itemEffect, int buyPrice, int sellPrice, int quantity){
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.itemDesc = itemDesc;
        this.itemEffect = itemEffect;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.quantity = quantity;
    }


    //getters

    public String getItemName() {
        return itemName;
    }

    public String getItemCategory() {
        return itemCategory;
    }

    public String getItemDesc() {
        return itemDesc;
    }

    public String getItemEffect() {
        return itemEffect;
    }

    public int getBuyPrice() {
        return buyPrice;
    }

    public int getSellPrice() {
        return sellPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    //setters

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setItemCategory(String itemCategory) {
        this.itemCategory = itemCategory;
    }

    public void setItemDesc(String itemDesc) {
        this.itemDesc = itemDesc;
    }

    public void setItemEffect(String itemEffect) {
        this.itemEffect = itemEffect;
    }

    public void setBuyPrice(int buyPrice) {
        this.buyPrice = buyPrice;
    }

    public void setSellPrice(int sellPrice) {
        this.sellPrice = sellPrice;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    //methods
    public void itemsDisplay(){
        if (buyPrice == 0)
            System.out.printf("%-20s %-20s %-80s %-80s %-16s P%-15d\n", itemName, itemCategory, itemDesc, itemEffect, "Not Sold", sellPrice);
        else
            System.out.printf("%-20s %-20s %-80s %-80s P%-15d P%-15d\n", itemName, itemCategory, itemDesc, itemEffect, buyPrice, sellPrice);
    }
}

/*abstract class UseItem{
    protected String itemName;
    UseItem(String itemName){
        this.itemName = itemName;
    }
    public abstract void use(Pokemon pokemon);
}

class HpUp extends UseItem{
    HpUp(){
        super("HP Up");
    }

    @Override
    public void use(Pokemon pokemon){
        System.out.println(pokemon.getName() + " used HP Up!");
        pokemon.setBaseStat(new BaseStats(pokemon.getBaseStat().getHp() + 10, pokemon.getBaseStat().getAttack(), pokemon.getBaseStat().getDefense(), pokemon.getBaseStat().getSpeed()));
        System.out.println("HP is now " + pokemon.getBaseStat().getHp());
    }
}

class Protein extends UseItem{
    Protein(){
        super("HP Up");
    }

    @Override
    public void use(Pokemon pokemon){
        System.out.println(pokemon.getName() + " used Protein!");
        pokemon.setBaseStat(new BaseStats(pokemon.getBaseStat().getHp(), pokemon.getBaseStat().getAttack() + 10, pokemon.getBaseStat().getDefense(), pokemon.getBaseStat().getSpeed()));
        System.out.println("Attack is now " + pokemon.getBaseStat().getAttack());
    }
}*/