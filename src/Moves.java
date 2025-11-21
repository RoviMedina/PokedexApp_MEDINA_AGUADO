public class Moves
{
    private String moveName;
    private String moveDesc;
    private String moveClassification;
    private String moveType1;
    private String moveType2;


    //constructors
    public Moves(String moveName, String moveDesc, String moveClassification, String moveType1, String moveType2){
        this.moveName = moveName;
        this.moveDesc = moveDesc;
        this.moveClassification = moveClassification;
        this.moveType1 = moveType1;
        this.moveType2 = moveType2;
    }


    //getters
    public String getMoveName() {
        return moveName;
    }

    public String getMoveDesc(){
        return moveDesc;
    }

    public String getMoveClassification() {
        return moveClassification;
    }

    public String getMoveType1() {
        return moveType1;
    }

    public String getMoveType2() {
        return moveType2;
    }


    //setters

    public void setMoveName(String moveName) {
        this.moveName = moveName;
    }

    public void setMoveDesc(String moveDesc) {
        this.moveDesc = moveDesc;
    }

    public void setMoveClassification(String moveClassification) {
        this.moveClassification = moveClassification;
    }

    public void setMoveType1(String moveType1) {
        this.moveType1 = moveType1;
    }

    public void setMoveType2(String moveType2) {
        this.moveType2 = moveType2;
    }


    //methods
    public void movesDisplay(){
        System.out.println("Name: " + moveName);
        System.out.println("Description: " + moveDesc);
        System.out.println("Calssification: " + moveClassification);
        System.out.println("Move Type 1: " + moveType1);
        System.out.println("Move Type 2: " + moveType2);
        System.out.println("--------------------------------------------");
    }
}
