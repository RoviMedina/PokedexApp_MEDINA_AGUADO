import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    static Scanner sc = new Scanner(System.in);
    private static int pokeCount = 0;
    private static int movesCount = 0;
    private static int itemsCount = 0;
    private static int trainersCount = 0;
    private static Moves[] defaultMoves = new Moves[4];


    public static ArrayList<Pokemon> pokemonList = new ArrayList<>();
    public static ArrayList<Moves> moveSet = new ArrayList<>();
    public static ArrayList<Items> itemList = new ArrayList<>();
    public static ArrayList<Trainers> trainerList = new ArrayList<>();

    public static void main(String[] args) {
        int choice = 0;
        /* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ DEFAULT DATABASE ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        try {
            BufferedReader openPokemonDB = new BufferedReader(new FileReader("PokemonDB.txt"));
            String chkr;
            while((chkr = openPokemonDB.readLine()) != null){
                int pokedexNumber = Integer.parseInt(chkr);
                String name = openPokemonDB.readLine();
                String type1 = openPokemonDB.readLine();
                String type2 = openPokemonDB.readLine();
                int baseLevel = Integer.parseInt(openPokemonDB.readLine());
                int evolvesFrom = Integer.parseInt(openPokemonDB.readLine());
                int evolvesTo = Integer.parseInt(openPokemonDB.readLine());
                int evolutionLevel = Integer.parseInt(openPokemonDB.readLine());
                int hp = Integer.parseInt(openPokemonDB.readLine());
                int attack = Integer.parseInt(openPokemonDB.readLine());
                int defense = Integer.parseInt(openPokemonDB.readLine());
                int speed = Integer.parseInt(openPokemonDB.readLine());
                BaseStats baseStats = new BaseStats(hp, attack, defense, speed);

                String moveName;
                Moves[] moveSets = new Moves[4];
                int i = 0;
                while(!(moveName = openPokemonDB.readLine()).equals(" ")){
                    String moveDesc = openPokemonDB.readLine();
                    String moveClassification = openPokemonDB.readLine();
                    String moveType1 = openPokemonDB.readLine();
                    String moveType2 = openPokemonDB.readLine();
                    Moves addMove = new Moves(moveName, moveDesc, moveClassification, moveType1, moveType2);
                    moveSets[i] = addMove;
                    i++;
                }

                pokemonList.add(new Pokemon(pokedexNumber, name, type1, type2, baseLevel, evolvesFrom, evolvesTo, evolutionLevel, baseStats, moveSets));
                pokeCount++;
            }
            openPokemonDB.close();

            BufferedReader openMovesDB = new BufferedReader(new FileReader("MovesDB.txt"));
            while((chkr = openMovesDB.readLine()) != null){
                String moveName = chkr;
                String moveDesc = openMovesDB.readLine();
                String moveClassification = openMovesDB.readLine();
                String moveType1 = openMovesDB.readLine();
                String moveType2 = openMovesDB.readLine();
                openMovesDB.readLine();
                moveSet.add(new Moves(moveName, moveDesc, moveClassification, moveType1, moveType2));
                movesCount++;
            }
            openMovesDB.close();


            BufferedReader openTrainersDB = new BufferedReader(new FileReader("TrainersDB.txt"));
            while((chkr = openTrainersDB.readLine()) != null){
                int trainerID = Integer.parseInt(chkr);
                String name = openTrainersDB.readLine();
                String birthdate = openTrainersDB.readLine();
                String sex = openTrainersDB.readLine();
                String hometown = openTrainersDB.readLine();
                String desc = openTrainersDB.readLine();
                int money = Integer.parseInt(openTrainersDB.readLine());
                openTrainersDB.readLine();
                ArrayList<Items> addItemsBought = new ArrayList<>();
                String itemsBought;
                while(!(itemsBought = openTrainersDB.readLine()).equals("---LINEUP---")){
                    String itemBoughtName = itemsBought;
                    String itemCategory = openTrainersDB.readLine();
                    String itemDesc = openTrainersDB.readLine();
                    String itemEffect = openTrainersDB.readLine();
                    int buyPrice = Integer.parseInt(openTrainersDB.readLine());
                    int sellPrice = Integer.parseInt(openTrainersDB.readLine());
                    int quantity = Integer.parseInt(openTrainersDB.readLine());
                    openTrainersDB.readLine();
                    Items itemsBoughtTemp = new Items(itemBoughtName, itemCategory, itemDesc, itemEffect, buyPrice, sellPrice, quantity);
                    addItemsBought.add(itemsBoughtTemp);
                }

                Pokemon[] pokeLineup = new Pokemon[6];
                String pokedexNumber;
                int lineUpCount = 0;
                while(!(pokedexNumber = openTrainersDB.readLine()).equals("---STORAGE---")){
                    String pokeName = openTrainersDB.readLine();
                    String type1 = openTrainersDB.readLine();
                    String type2 = openTrainersDB.readLine();
                    int baseLevel = Integer.parseInt(openTrainersDB.readLine());
                    int evolvesFrom = Integer.parseInt(openTrainersDB.readLine());
                    int evolvesTo = Integer.parseInt(openTrainersDB.readLine());
                    int evolutionLevel = Integer.parseInt(openTrainersDB.readLine());
                    int hp = Integer.parseInt(openTrainersDB.readLine());
                    int attack = Integer.parseInt(openTrainersDB.readLine());
                    int defense = Integer.parseInt(openTrainersDB.readLine());
                    int speed = Integer.parseInt(openTrainersDB.readLine());
                    BaseStats baseStats = new BaseStats(hp, attack, defense, speed);

                    String moveName;
                    Moves[] moveSets = new Moves[4];
                    int i = 0;
                    while(!(moveName = openTrainersDB.readLine()).equals(" ")){
                        String moveDesc = openTrainersDB.readLine();
                        String moveClassification = openTrainersDB.readLine();
                        String moveType1 = openTrainersDB.readLine();
                        String moveType2 = openTrainersDB.readLine();
                        Moves addMove = new Moves(moveName, moveDesc, moveClassification, moveType1, moveType2);
                        moveSets[i] = addMove;
                        i++;
                    }

                    Pokemon addToLineup = new Pokemon(Integer.parseInt(pokedexNumber), pokeName, type1, type2, baseLevel, evolvesFrom, evolvesTo, evolutionLevel, baseStats, moveSets);
                    pokeLineup[lineUpCount] = addToLineup;
                    lineUpCount++;
                }

                ArrayList<Pokemon> addToStorage = new ArrayList<>();
                String pokedexNumber2;
                while(!(pokedexNumber2 = openTrainersDB.readLine()).equals("---END---")){
                    String pokeName = openTrainersDB.readLine();
                    String type1 = openTrainersDB.readLine();
                    String type2 = openTrainersDB.readLine();
                    int baseLevel = Integer.parseInt(openTrainersDB.readLine());
                    int evolvesFrom = Integer.parseInt(openTrainersDB.readLine());
                    int evolvesTo = Integer.parseInt(openTrainersDB.readLine());
                    int evolutionLevel = Integer.parseInt(openTrainersDB.readLine());
                    int hp = Integer.parseInt(openTrainersDB.readLine());
                    int attack = Integer.parseInt(openTrainersDB.readLine());
                    int defense = Integer.parseInt(openTrainersDB.readLine());
                    int speed = Integer.parseInt(openTrainersDB.readLine());
                    BaseStats baseStats = new BaseStats(hp, attack, defense, speed);

                    String moveName;
                    Moves[] moveSets = new Moves[4];
                    int i = 0;
                    while(!(moveName = openTrainersDB.readLine()).equals(" ")){
                        String moveDesc = openTrainersDB.readLine();
                        String moveClassification = openTrainersDB.readLine();
                        String moveType1 = openTrainersDB.readLine();
                        String moveType2 = openTrainersDB.readLine();
                        Moves addMove = new Moves(moveName, moveDesc, moveClassification, moveType1, moveType2);
                        moveSets[i] = addMove;
                        i++;
                    }

                    addToStorage.add(new Pokemon(Integer.parseInt(pokedexNumber2), pokeName, type1, type2, baseLevel, evolvesFrom, evolvesTo, evolutionLevel, baseStats, moveSets));
                }
                trainerList.add(new Trainers(trainerID, name, birthdate, sex, hometown, desc, money, addItemsBought, pokeLineup, addToStorage));
                trainersCount++;
            }
            openTrainersDB.close();


            BufferedReader openItemsDB = new BufferedReader(new FileReader("ItemsDB.txt"));
            while((chkr = openItemsDB.readLine()) != null){
                String itemName = chkr;
                String itemCategory = openItemsDB.readLine();
                String itemDesc = openItemsDB.readLine();
                String itemEffect = openItemsDB.readLine();
                int buyPrice = Integer.parseInt(openItemsDB.readLine());
                int sellPrice = Integer.parseInt(openItemsDB.readLine());
                itemList.add(new Items(itemName, itemCategory, itemDesc, itemEffect, buyPrice, sellPrice));
                openItemsDB.readLine();
                itemsCount++;
            }
            openItemsDB.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        defaultMoves[0] = moveSet.get(0);
        defaultMoves[1] = moveSet.get(1);
/* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ MAIN MENU ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        do
        {
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Main Menu");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("1. Pokedex");
            System.out.println("2. Moves");
            System.out.println("3. Items");
            System.out.println("4. Trainers");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            if(choice < 1 || choice > 5){
                System.out.println("\n" + "Invalid input!");
                sc.nextLine();
            }
            switch(choice){
                case 1: pokedexModule(); break;
                case 2: movesModule(); break;
                case 3: itemsModule(); break;
                case 4: trainersModule(); break;
            }

        } while (choice != 5);
            
        boolean exit = false;
        do{
            System.out.println("Save and exit? (Y/N)");
            String save = sc.nextLine();
            if(save.equalsIgnoreCase("Y")){
                exit = true;
                {
                    try {
                        BufferedWriter savePokemonDB = new BufferedWriter(new FileWriter("PokemonDB.txt"));
                        for(int i = 0; i < pokeCount; i++){
                            savePokemonDB.write(pokemonList.get(i).getPokedexNumber() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getName() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getType1() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getType2() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getBaseLevel() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getEvolvesFrom() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getEvolvesTo() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getEvolutionLevel() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getBaseStat().getHp() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getBaseStat().getAttack() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getBaseStat().getDefense() + "\n");
                            savePokemonDB.write(pokemonList.get(i).getBaseStat().getSpeed() + "\n");
                            int j = 0;
                            while(pokemonList.get(i).getMoveSet()[j] != null){
                                savePokemonDB.write(pokemonList.get(i).getMoveSet()[j].getMoveName() + "\n");
                                savePokemonDB.write(pokemonList.get(i).getMoveSet()[j].getMoveDesc() + "\n");
                                savePokemonDB.write(pokemonList.get(i).getMoveSet()[j].getMoveClassification() + "\n");
                                savePokemonDB.write(pokemonList.get(i).getMoveSet()[j].getMoveType1() + "\n");
                                savePokemonDB.write(pokemonList.get(i).getMoveSet()[j].getMoveType2() + "\n");
                                j++;
                            }
                            savePokemonDB.write(" \n");
                        }
                        savePokemonDB.close();


                        BufferedWriter saveMovesDB = new BufferedWriter(new FileWriter("MovesDB.txt"));
                        for(int i = 0; i < movesCount; i++){
                            saveMovesDB.write(moveSet.get(i).getMoveName() + "\n");
                            saveMovesDB.write(moveSet.get(i).getMoveDesc() + "\n");
                            saveMovesDB.write(moveSet.get(i).getMoveClassification() + "\n");
                            saveMovesDB.write(moveSet.get(i).getMoveType1() + "\n");
                            saveMovesDB.write(moveSet.get(i).getMoveType2() + "\n");
                            saveMovesDB.write(" \n");
                        }
                        saveMovesDB.close();


                        BufferedWriter saveTrainersDB = new BufferedWriter(new FileWriter("TrainersDB.txt"));
                        for(int i = 0; i < trainersCount; i++){
                            saveTrainersDB.write(trainerList.get(i).getTrainerID() + "\n");
                            saveTrainersDB.write(trainerList.get(i).getName() + "\n");
                            saveTrainersDB.write(trainerList.get(i).getBirthdate() + "\n");
                            saveTrainersDB.write(trainerList.get(i).getSex() + "\n");
                            saveTrainersDB.write(trainerList.get(i).getHometown() + "\n");
                            saveTrainersDB.write(trainerList.get(i).getDesc() + "\n");
                            saveTrainersDB.write(trainerList.get(i).getMoney() + "\n");
                            saveTrainersDB.write("---ITEMS---\n");
                            for(int j = 0; j < trainerList.get(i).getItemsBought().size(); j++){
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getItemName() + "\n");
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getItemCategory() + "\n");
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getItemDesc() + "\n");
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getItemEffect() + "\n");
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getBuyPrice() + "\n");
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getSellPrice() + "\n");
                                saveTrainersDB.write(trainerList.get(i).getItemsBought().get(j).getQuantity() + "\n");
                                saveTrainersDB.write(" \n");
                            }
                            saveTrainersDB.write("---LINEUP---\n");
                            int k = 0;
                            if(trainerList.get(i).getLineup()[0] != null){
                                while(k < 6){
                                    if((trainerList.get(i).getLineup()[k]) != null){
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getPokedexNumber() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getName() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getType1() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getType2() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getBaseLevel() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getEvolvesFrom() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getEvolvesTo() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getEvolutionLevel() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getBaseStat().getHp() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getBaseStat().getAttack() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getBaseStat().getDefense() + "\n");
                                        saveTrainersDB.write(trainerList.get(i).getLineup()[k].getBaseStat().getSpeed() + "\n");
                                        int l = 0;
                                        while(l < 4){
                                            if(trainerList.get(i).getLineup()[k].getMoveSet()[l] != null){
                                                saveTrainersDB.write(trainerList.get(i).getLineup()[k].getMoveSet()[l].getMoveName() + "\n");
                                                saveTrainersDB.write(trainerList.get(i).getLineup()[k].getMoveSet()[l].getMoveDesc() + "\n");
                                                saveTrainersDB.write(trainerList.get(i).getLineup()[k].getMoveSet()[l].getMoveClassification() + "\n");
                                                saveTrainersDB.write(trainerList.get(i).getLineup()[k].getMoveSet()[l].getMoveType1() + "\n");
                                                saveTrainersDB.write(trainerList.get(i).getLineup()[k].getMoveSet()[l].getMoveType2() + "\n");
                                            }
                                            l++;
                                        }
                                    }
                                    if((trainerList.get(i).getLineup()[k]) != null)
                                        saveTrainersDB.write(" \n");

                                    k++;
                                }
                            }
                            saveTrainersDB.write("---STORAGE---\n");
                            int m = 0;
                            if(!trainerList.get(i).getStorage().isEmpty()){
                                while(m < trainerList.get(i).getStorage().size()){
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getPokedexNumber() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getName() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getType1() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getType2() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getBaseLevel() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getEvolvesFrom() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getEvolvesTo() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getEvolutionLevel() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getBaseStat().getHp() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getBaseStat().getAttack() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getBaseStat().getDefense() + "\n");
                                    saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getBaseStat().getSpeed() + "\n");
                                    int n = 0;
                                    while(n < 4){
                                        if(trainerList.get(i).getStorage().get(m).getMoveSet()[n] != null){
                                            saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getMoveSet()[n].getMoveName() + "\n");
                                            saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getMoveSet()[n].getMoveDesc() + "\n");
                                            saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getMoveSet()[n].getMoveClassification() + "\n");
                                            saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getMoveSet()[n].getMoveType1() + "\n");
                                            saveTrainersDB.write(trainerList.get(i).getStorage().get(m).getMoveSet()[n].getMoveType2() + "\n");
                                        }
                                        n++;
                                    }
                                    m++;
                                    saveTrainersDB.write(" \n");
                                }
                            }

                            saveTrainersDB.write("---END---\n");
                        }
                        saveTrainersDB.close();


                        BufferedWriter saveItemsDB = new BufferedWriter(new FileWriter("ItemsDB.txt"));
                        for(int i = 0; i < itemsCount; i++){
                            saveItemsDB.write(itemList.get(i).getItemName() + "\n");
                            saveItemsDB.write(itemList.get(i).getItemCategory() + "\n");
                            saveItemsDB.write(itemList.get(i).getItemDesc() + "\n");
                            saveItemsDB.write(itemList.get(i).getItemEffect() + "\n");
                            saveItemsDB.write(itemList.get(i).getBuyPrice() + "\n");
                            saveItemsDB.write(itemList.get(i).getSellPrice() + "\n");
                            saveItemsDB.write(" \n");
                        }
                        saveItemsDB.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            else if(save.equalsIgnoreCase("N")){
                exit = true;
            }
        }while(!exit);
        

    }

    public static void pokedexModule(){
        int choice = 1;
        do{
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Pokedex Module");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("1. Add new Pokemon");
            System.out.println("2. Display all Pokemon");
            System.out.println("3. Search for Pokemon");
            System.out.println("4. Back to main menu");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            if(choice < 1 || choice > 4){
                System.out.println("\n" + "Invalid input!");
                sc.nextLine();
            }
            switch(choice){
                case 1: addPokemon(); break;
                case 2: viewPokemonSet(); break;
                case 3: searchPokemon(); break;
            }
        } while(choice != 4);
    }

    public static void movesModule(){
        int choice = 1;
        do{
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Moves Module");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("1. Add new moves");
            System.out.println("2. Display all moves");
            System.out.println("3. Search for moves");
            System.out.println("4. Back to main menu");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            if(choice < 1 || choice > 4){
                System.out.println("\n" + "Invalid input!");
                sc.nextLine();
            }
            switch(choice){
                case 1:  addMove(); break;
                case 2:  viewMoves(); break;
                case 3:  searchMove(); break;
            }
        } while(choice != 4);
    }

    public static void itemsModule(){
        int choice = 1;
        do{
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Items Module");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("1. Display all items");
            System.out.println("2. Search for items");
            System.out.println("3. Back to main menu");
            choice = sc.nextInt();
            sc.nextLine();
            if(choice < 1 || choice > 3){
                System.out.println("\n" + "Invalid input!");
                sc.nextLine();
            }
            switch(choice){
                case 1: viewItems();
                        sc.nextLine();
                        break;
                case 2: searchItems(); break;
            }
        } while(choice != 3);
    }

    public static void trainersModule(){
        int choice = 1;
        do{
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("Trainers Module");
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("1. Display all trainers");
            System.out.println("2. Add trainer");
            System.out.println("3. Back to main menu");
            choice = sc.nextInt();
            sc.nextLine();
            if(choice < 1 || choice > 4){
                System.out.println("\n" + "Invalid input!");
                sc.nextLine();
            }
            switch(choice){
                case 1:
                    viewTrainers();
                        System.out.print("Enter Trainer ID to select a trainer (Input 0 to go back): ");
                        int selectedID = sc.nextInt();
                        sc.nextLine();

                    if (selectedID == 0 || selectedID > trainerList.size()) break;

                    int trainerMenuChoice;
                    do{
                            System.out.println("Trainer " + trainerList.get(selectedID-1).getName()  + ":");
                            System.out.println("1. Buy Item");
                            System.out.println("2. Sell item");
                            System.out.println("3. Use Item");
                            System.out.println("4. Your Pokemon");
                            System.out.println("5. Back to Trainer's Module");
                            System.out.print("Enter choice: ");
                            trainerMenuChoice = sc.nextInt();
                            sc.nextLine();

                            switch(trainerMenuChoice){
                                case 1: buyItem(selectedID-1); break;
                                case 2: sellItem(selectedID-1); break;
                                case 3: useItem(selectedID-1); break;
                                case 4:
                                    do{
                                        System.out.println("1. View Pokemon Lineup");
                                        System.out.println("2. Add Pokemon to Lineup");
                                        System.out.println("3. View Pokemon Storage");
                                        System.out.println("4. Send Pokemon to Storage");
                                        System.out.println("5. Switch Pokemon from storage");
                                        System.out.println("6. Release Pokemon");
                                        System.out.println("7. View moves");
                                        System.out.println("8. Teach moves");
                                        System.out.println("9. Forget moves");
                                        System.out.println("10. Go back");
                                        System.out.print("Enter choice: ");
                                        trainerMenuChoice = sc.nextInt();
                                        sc.nextLine();
                                        switch (trainerMenuChoice){
                                            case 1: viewLineUp(selectedID-1); break;
                                            case 2: addToLineup(selectedID-1); break;
                                            case 3: viewStorage(selectedID-1); break;
                                            case 4: sendToStorage(selectedID - 1); break;
                                            case 5: switchPokemon(selectedID-1); break;
                                            case 6: releasePokemon(selectedID-1); break;
                                            case 7: viewPokemoveSet(selectedID-1); break;
                                            case 8: teachMoves(selectedID-1); break;
                                            case 9: forgetMoves(selectedID-1); break;
                                        }
                                    }while(trainerMenuChoice != 10);
                                    break;
                                case 5: trainerMenuChoice = 0; break;
                            }
                    }while(trainerMenuChoice != 0);
                    break;
                case 2: addTrainer(); break;
            }
        } while(choice != 3);
    }


/* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ POKEMON MODULE ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public static void addPokemon(){
        System.out.print("Enter pokedex number: ");
        int pokedexNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter pokemon name: ");
        String name = sc.nextLine();
        System.out.print("Enter pokemon type 1: ");
        String type1 = sc.nextLine();
        System.out.print("Enter pokemon type 2 (enter 'none' if none): ");
        String type2 = sc.nextLine();
        if (type2.equalsIgnoreCase("None")) {
            type2 = "None";
        }
        System.out.print("Enter base level: ");
        int baseLevel = sc.nextInt();
        System.out.print("Enter evolves from Pokedex number (enter 0 if none): ");
        int evolesFrom = sc.nextInt();
        System.out.print("Enter evolves to Pokedex number (enter 0 if none): ");
        int evolvesTo = sc.nextInt();
        System.out.print("Enter evolution level (enter 0 if none): ");
        int evolutionLevel = sc.nextInt();

        System.out.println("Enter base stats: ");
        System.out.print("HP: ");
        int hp = sc.nextInt();
        System.out.print("Attack: ");
        int attack = sc.nextInt();
        System.out.print("Defense: ");
        int defense = sc.nextInt();
        System.out.print("Speed: ");
        int speed = sc.nextInt();

        pokemonList.add(new Pokemon(pokedexNumber, name, type1, type2, baseLevel, evolesFrom, evolvesTo, evolutionLevel, new BaseStats(hp, attack, defense, speed), defaultMoves));
        pokeCount++;
        System.out.println("Pokemon successfully added!");
        sc.nextLine();
        sc.nextLine();
    }

    public static void searchPokemon(){
        boolean found = false;
        if(pokeCount == 0){
            System.out.println("There are no pokemon in the database.");
            sc.nextLine();
        }
        else{
            System.out.print("Enter keyword: ");
            String keyword = sc.nextLine().toLowerCase();

            for (int i = 0; i < pokeCount; i++){
                String name = pokemonList.get(i).getName().toLowerCase();
                String type1 = pokemonList.get(i).getType1().toLowerCase();
                String type2 = pokemonList.get(i).getType2().toLowerCase();
                String baseLevel = Integer.toString(pokemonList.get(i).getBaseLevel());
                String evolutionLevel = Integer.toString(pokemonList.get(i).getBaseLevel());
                String hp = Integer.toString(pokemonList.get(i).getBaseStat().getHp());
                String attack = Integer.toString(pokemonList.get(i).getBaseStat().getAttack());
                String defense = Integer.toString(pokemonList.get(i).getBaseStat().getDefense());
                String speed = Integer.toString(pokemonList.get(i).getBaseStat().getSpeed());

                if(name.contains(keyword) || type1.contains(keyword) || type2.contains(keyword) || baseLevel.contains(keyword) || evolutionLevel.contains(keyword) || hp.contains(keyword) || attack.contains(keyword) || defense.contains(keyword) || speed.contains(keyword)) {
                    pokemonList.get(i).pokeDisplay();
                    found = true;
                }
            }
            sc.nextLine();
        }
        if(!found){
            System.out.println("No such pokemon");
            sc.nextLine();
        }
    }

    public static void viewPokemonSet(){
        if (pokeCount == 0){
            System.out.println("There are no pokemon in the database.");
        }
        else {
            for (int i = 0; i < pokeCount; i++) {
                System.out.println("--------------------------------------------");
                System.out.println("POKEMON #" + (i + 1));
                pokemonList.get(i).pokeDisplay();
            }
        }
        System.out.print("\nSelect pokemon index number (Input 0 to exit): ");
        int choice = sc.nextInt();
        sc.nextLine();
        if(choice != 0){
            pokemonList.get(choice-1).cry();
            sc.nextLine();
            sc.nextLine();
        }
    }



    /* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ MOVES MODULE ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public static void addMove(){
        System.out.print("Enter move name: ");
        String moveName = sc.nextLine();
        System.out.print("Enter description: ");
        String moveDesc = sc.nextLine();
        System.out.print("Enter move classification: ");
        String moveClassification = sc.nextLine();
        System.out.print("Enter move type (TM or HM): ");
        String moveType1 = sc.nextLine();
        System.out.print("Enter 2nd type of the move (Type 'none' if none): ");
        String moveType2 = sc.nextLine();
        if (moveType2.equalsIgnoreCase("None")) {
            moveType2 = "None";
        }
        moveSet.add(new Moves(moveName, moveDesc, moveClassification, moveType1, moveType2));
        movesCount++;
        System.out.println("Move successfully added!");
        sc.nextLine();
    }

    public static void viewMoves(){
        if (movesCount == 0){
            System.out.println("There are no moves in the database.");
        }
        else {
            for (int i = 0; i < movesCount; i++) {
                System.out.println("--------------------------------------------");
                System.out.println("Move #" + (i + 1));
                moveSet.get(i).movesDisplay();
            }
        }
        sc.nextLine();
    }

    public static void viewPokemoveSet(int selectedID){
        Trainers trainer = trainerList.get(selectedID);
        Pokemon[] lineup = trainer.getLineup();

        System.out.println("Trainer's Lineup:");
        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] != null)
                System.out.println((i + 1) + ". " + lineup[i].getName());
        }

        System.out.print("Choose Pokémon to view move set: ");
        int pokeIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (pokeIndex < 0 || pokeIndex >= lineup.length || lineup[pokeIndex] == null) {
            System.out.println("Invalid choice.");
            return;
        }

        Pokemon target = lineup[pokeIndex];

        System.out.println("Available Moves:");
        for (int i = 0; i < 4; i++) {
            if(target.getMoveSet()[i] != null){
                System.out.println((i + 1) + ". " + target.getMoveSet()[i].getMoveName());
            }
        }
        sc.nextLine();
    }

    public static void searchMove(){
        boolean found = false;
        if(movesCount == 0){
            System.out.println("There are no moves in the database.");
            sc.nextLine();
        }
        else{
            System.out.print("Enter keyword: ");
            String keyword = sc.nextLine().toLowerCase();

            for (int i = 0; i < movesCount; i++){
                String moveName = moveSet.get(i).getMoveName().toLowerCase();
                String moveDesc = moveSet.get(i).getMoveDesc().toLowerCase();
                String moveClassification = moveSet.get(i).getMoveClassification().toLowerCase();
                String moveType1 = moveSet.get(i).getMoveType1().toLowerCase();
                String moveType2 = moveSet.get(i).getMoveType2().toLowerCase();

                if(moveName.contains(keyword) || moveDesc.contains(keyword) || moveClassification.contains(keyword) || moveType1.contains(keyword) || moveType2.contains(keyword)) {
                    moveSet.get(i).movesDisplay();
                    found = true;
                }
            }
        }
        if(!found){
            System.out.println("No such move");
        }
        sc.nextLine();
    }



    /* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ ITEMS MODULE ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public static void viewItems(){
        if (itemsCount == 0){
            System.out.println("There are no items in the database.");
        }
        else {
            System.out.printf("%-20s %-20s %-80s %-80s %-15s %-15s\n", "Item name", "Category", "Short Description", "Effect", "Buying Price", "Selling Price");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            for (int i = 0; i < itemsCount; i++) {
                itemList.get(i).itemsDisplay();
            }
        }
    }

    public static void searchItems(){
        boolean found = false;
        if(itemsCount == 0){
            System.out.println("There are no items in the database.");
        }
        else{
            System.out.print("Enter keyword: ");
            String keyword = sc.nextLine().toLowerCase();
            System.out.printf("%-20s %-20s %-80s %-80s %-15s %-15s\n", "Item name", "Category", "Short Description", "Effect", "Buy Price", "Sell Price");
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            for (int i = 0; i < itemsCount; i++){
                String itemName = itemList.get(i).getItemName().toLowerCase();
                String itemCategory = itemList.get(i).getItemCategory().toLowerCase();
                String itemDesc = itemList.get(i).getItemDesc().toLowerCase();
                String itemEffect = itemList.get(i).getItemEffect().toLowerCase();
                String buyPrice = Integer.toString(itemList.get(i).getBuyPrice());
                String sellPrice = Integer.toString(itemList.get(i).getSellPrice());

                if(itemName.contains(keyword) || itemCategory.contains(keyword) || itemDesc.contains(keyword) || itemEffect.contains(keyword) || buyPrice.contains(keyword) || sellPrice.contains(keyword)){
                    itemList.get(i).itemsDisplay();
                    found = true;
                }
            }
        }
        if(!found){
            System.out.println("No such item");
        }
        sc.nextLine();
    }

/* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ TRAINER MODULE ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public static void addTrainer(){
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Birthdate: ");
        String birthdate = sc.nextLine();
        System.out.print("Enter Sex: ");
        String sex = sc.nextLine();
        System.out.print("Enter hometown: ");
        String hometown = sc.nextLine();
        System.out.print("Enter description: ");
        String description = sc.nextLine();
        trainersCount++;
        trainerList.add(new Trainers(trainersCount, name, birthdate, sex, hometown, description, 1000000));
        System.out.println("Trainer successfully added!");
        sc.nextLine();
    }

    public static void buyItem(int selectedID){

        viewItems();
        System.out.println("You have: P" + trainerList.get(selectedID).getMoney());
        System.out.print("Enter item name: ");
        String itemChoice = sc.nextLine();
        boolean found = false;
        boolean proceed = false;
        String itemNameChkr;
        String itemName = null;
        String itemCategory = null;
        String itemDesc = null;
        String itemEffect = null;
        int buyPrice = 0;
        int sellPrice = 0;
        int quantity;

        for (int i = 0; i < itemsCount; i++){
            itemNameChkr = itemList.get(i).getItemName();

            if(itemNameChkr.equalsIgnoreCase(itemChoice)){
                itemName = itemList.get(i).getItemName();
                itemCategory = itemList.get(i).getItemCategory();
                itemDesc = itemList.get(i).getItemDesc();
                itemEffect = itemList.get(i).getItemEffect();
                buyPrice = itemList.get(i).getBuyPrice();
                sellPrice = itemList.get(i).getSellPrice();
                found = true;
            }

        }

        if(!found){
            System.out.println("Item does not exist!");
            sc.nextLine();
        }
        else{
            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();
            sc.nextLine();

            while(!proceed){
                if(trainerList.get(selectedID).getMoney() < (buyPrice * quantity)){
                    System.out.println("Not enough money!");
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                }
                else if(quantity == 0){
                    System.out.println("Quantity cannot be 0!");
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                }
                else if(quantity > 50){
                    System.out.println("Quantity cannot be more than 50!");
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                }
                else{
                    proceed = true;
                }
            }
            boolean contains = false;
            for(int j = 0; j < trainerList.get(selectedID).getItemsBought().size(); j++){
                if(trainerList.get(selectedID).getItemsBought().get(j).getItemName().equalsIgnoreCase(itemName) && trainerList.get(selectedID).getItemsBought().size() < 10 && trainerList.get(selectedID).getItemsBought().get(j).getQuantity() + quantity <= 50){
                    trainerList.get(selectedID).getItemsBought().get(j).setQuantity(trainerList.get(selectedID).getItemsBought().get(j).getQuantity() + quantity);
                    contains = true;
                }
                else if(trainerList.get(selectedID).getItemsBought().size() == 10){
                    System.out.println("Max number of unique items reached!");
                    System.out.println("Please sell an item");
                    sc.nextLine();
                    sellItem(selectedID);
                    return;
                }
                else if(trainerList.get(selectedID).getItemsBought().get(j).getItemName().equalsIgnoreCase(itemName) && trainerList.get(selectedID).getItemsBought().get(j).getQuantity() + quantity >= 50){
                    System.out.println("Item stack cannot exceed 50!");
                    sc.nextLine();
                    return;
                }
            }
            if(!contains){
                trainerList.get(selectedID).getItemsBought().add(new Items(itemName, itemCategory, itemDesc, itemEffect, buyPrice, sellPrice, quantity));
            }
            trainerList.get(selectedID).setMoney(trainerList.get(selectedID).getMoney() - (buyPrice * quantity));
            System.out.println("Item bought successfully!");
            sc.nextLine();
        }
    }

    public static void sellItem(int selectedID){
        ArrayList<Items> itemsBought1 = trainerList.get(selectedID).getItemsBought();
        System.out.printf("%-20s %-20s %-80s %-80s %-15s %-10s\n", "Item name", "Category", "Short Description", "Effect", "Sell Price", "Quantity");
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        for(int i = 0; i < trainerList.get(selectedID).getItemsBought().size(); i++){
            String name = itemsBought1.get(i).getItemName();
            String itemCategory = itemsBought1.get(i).getItemCategory();
            String itemDesc = itemsBought1.get(i).getItemDesc();
            String itemEffect = itemsBought1.get(i).getItemEffect();
            int sellPrice = itemsBought1.get(i).getSellPrice();
            int quantity = itemsBought1.get(i).getQuantity();
            System.out.printf("%-20s %-20s %-80s %-80s P%-15d %-10d\n", name, itemCategory, itemDesc, itemEffect, sellPrice, quantity);
        }
        System.out.println("You have: P" + trainerList.get(selectedID).getMoney());

        ArrayList<Items> itemsBought2 = trainerList.get(selectedID).getItemsBought();
        boolean found = false;
        boolean proceed = false;
        int price = 0;
        int foundAt = 0;
        System.out.print("Enter item name: ");
        String itemChoice = sc.nextLine();
        for (int i = 0; i < itemsBought2.size(); i++){
            String itemName = itemsBought2.get(i).getItemName();
            int sellPrice = itemsBought2.get(i).getSellPrice();

            if(itemName.equalsIgnoreCase(itemChoice)){
                found = true;
                price = sellPrice;
                foundAt = i;
            }
        }
        if(!found){
            System.out.println("Item does not exist!");
            sc.nextLine();
        }
        else{
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            while(!proceed){
                if(itemsBought2.get(foundAt).getQuantity() < quantity){
                    System.out.println("Not enough items!");
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                }
                else if(quantity == 0){
                    System.out.println("Quantity cannot be 0!");
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                }
                else if(quantity > 50){
                    System.out.println("Quantity cannot be more than 50!");
                    System.out.print("Enter quantity: ");
                    quantity = sc.nextInt();
                }
                else{
                    proceed = true;
                }
            }
            trainerList.get(selectedID).setMoney(trainerList.get(selectedID).getMoney() + (price * quantity));
            if(itemsBought2.get(foundAt).getQuantity() == quantity){
                trainerList.get(selectedID).getItemsBought().remove(foundAt);
            }
            else{
                trainerList.get(selectedID).getItemsBought().get(foundAt).setQuantity(trainerList.get(selectedID).getItemsBought().get(foundAt).getQuantity() - quantity);
            }

            System.out.println("Item/s sold successfully!");
            System.out.println("Trainer " + trainerList.get(selectedID).getName() + " now has P" + trainerList.get(selectedID).getMoney());
            sc.nextLine();
            sc.nextLine();
        }
    }

    public static Pokemon findPokemonByPokedexNumber(int number) {
        for (Pokemon p : pokemonList) {
            if (p.getPokedexNumber() == number) {
                return p;
            }
        }
        return null;
    }

    public static void useItem(int selectedID){
        Trainers trainer = trainerList.get(selectedID);
        ArrayList<Items> items = trainer.getItemsBought();
        Pokemon[] lineup = trainer.getLineup();

        if (items == null || items.isEmpty()){
            System.out.println("Trainer has no items.");
            sc.nextLine();
            return;
        }

        for(int i = 0; i < items.size(); i++){
            if (items.get(i) != null){
                System.out.println((i + 1) + ". " + items.get(i).getItemName());
            }
        }
        System.out.print("Which item would you like to use?: ");

        int itemChoice = sc.nextInt() - 1;
        sc.nextLine();

        if (itemChoice < 0 || itemChoice >= items.size() || items.get(itemChoice) == null){
            System.out.println("Invalid item selected.");
            sc.nextLine();
            return;
        }

        Items selectedItem = items.get(itemChoice);

        for (int i = 0; i < lineup.length; i++){
            if (lineup[i] != null){
                System.out.println((i+1) + ". " + lineup[i].getName());
            }
        }
        System.out.print("Choose Pokemon to use item on: ");

        int pokeChoice = sc.nextInt() - 1;
        sc.nextLine();

        if (pokeChoice < 0 || pokeChoice >= lineup.length || lineup[pokeChoice] == null){
            System.out.println("Invalid choice.");
            sc.nextLine();
            return;
        }

        Pokemon target = lineup[pokeChoice];
        BaseStats stats = target.getBaseStat();

        String name = selectedItem.getItemName().toLowerCase();

        Pokemon evolved = findPokemonByPokedexNumber(target.getEvolvesTo());

        switch (name) {
            case "hp up":
                stats.setHp(stats.getHp() + 10);
                break;
            case "protein":
                stats.setAttack(stats.getAttack() + 10);
                break;
            case "iron":
                stats.setDefense(stats.getDefense() + 10);
                break;
            case "carbos":
                stats.setSpeed(stats.getSpeed() + 10);
                break;
            case "health feather":
                stats.setHp(stats.getHp() + 1);
                break;
            case "muscle feather":
                stats.setAttack(stats.getAttack() + 1);
                break;
            case "resist feather":
                stats.setDefense(stats.getDefense() + 1);
                break;
            case "swift feather":
                stats.setSpeed(stats.getSpeed() + 1);
                break;
            case "rare candy":
                int newLevel = target.getBaseLevel() + 1;
                System.out.println(target.getName() + "'s stats is now: ");
                System.out.println("HP: " + stats.getHp() + " -> " + stats.getHp() * 1.1);
                System.out.println("Attack: " + stats.getAttack() + " -> " + stats.getAttack() * 1.1);
                System.out.println("Defense: " + stats.getDefense() + " -> " + stats.getDefense() * 1.1);
                System.out.println("Speed: " + stats.getSpeed() + " -> " + stats.getSpeed() * 1.1);
                target.setBaseLevel(newLevel);
                stats.setHp((int)(stats.getHp() * 1.1));
                stats.setAttack((int)(stats.getAttack() * 1.1));
                stats.setDefense((int)(stats.getDefense() * 1.1));
                stats.setSpeed((int)(stats.getSpeed() * 1.1));

                if (newLevel >= target.getEvolutionLevel() && target.getEvolvesTo() != 0) {
                    if (evolved != null) {
                        target.setPokedexNumber(evolved.getPokedexNumber());
                        target.setName(evolved.getName());
                        target.setType1(evolved.getType1());
                        target.setType2(evolved.getType2());
                        target.setEvolvesFrom(evolved.getEvolvesFrom());
                        target.setEvolvesTo(evolved.getEvolvesTo());
                        target.setEvolutionLevel(evolved.getEvolutionLevel());
                        System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                        sc.nextLine();
                    }
                }
                break;
            case "fire stone":
                if(target.getName().toLowerCase().contains("vulpix")){
                        target.setPokedexNumber(evolved.getPokedexNumber());
                        target.setName(evolved.getName());
                        target.setType1(evolved.getType1());
                        target.setType2(evolved.getType2());
                        target.setEvolvesFrom(evolved.getEvolvesFrom());
                        target.setEvolvesTo(evolved.getEvolvesTo());
                        target.setEvolutionLevel(evolved.getEvolutionLevel());
                        if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                            target.setBaseStat(evolved.getBaseStat());
                        }
                        System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                        sc.nextLine();
                }
                break;
            case "water stone":
                if(target.getName().toLowerCase().contains("poliwhirl")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "thunder stone":
                if(target.getName().toLowerCase().contains("pikachu")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "leaf stone":
                if(target.getName().toLowerCase().contains("gloom")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "moon stone":
                if(target.getName().toLowerCase().contains("clefairy")){
                    evolved = findPokemonByPokedexNumber(target.getEvolvesTo());
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "sun stone":
                if(target.getName().toLowerCase().contains("sunkern")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "shiny stone":
                if(target.getName().toLowerCase().contains("togetic")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "dusk stone":
                if(target.getName().toLowerCase().contains("murkrow")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "dawn stone":
                if(target.getName().toLowerCase().contains("kirlia")){
                    evolved = findPokemonByPokedexNumber(475);
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;
            case "ice stone":
                if(target.getName().toLowerCase().contains("darumaka")){
                    target.setPokedexNumber(evolved.getPokedexNumber());
                    target.setName(evolved.getName());
                    target.setType1(evolved.getType1());
                    target.setType2(evolved.getType2());
                    target.setEvolvesFrom(evolved.getEvolvesFrom());
                    target.setEvolvesTo(evolved.getEvolvesTo());
                    target.setEvolutionLevel(evolved.getEvolutionLevel());
                    if(target.getBaseStat().getAttack() < evolved.getBaseStat().getAttack()){
                        target.setBaseStat(evolved.getBaseStat());
                    }
                    System.out.println("Your Pokémon evolved into " + evolved.getName() + "!");
                    sc.nextLine();
                }
                break;

            default:
                System.out.println("Invalid choice.");
                sc.nextLine();
                return;
        }

        items.remove(itemChoice);
        System.out.println("Used " + selectedItem.getItemName() + " on " + target.getName());
    }

    public static void viewLineUp(int selectedID) {
        Trainers trainer = trainerList.get(selectedID);
        Pokemon[] lineup = trainer.getLineup();
        int choice = 1;

        System.out.println("Current Lineup:");
        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] != null)
                System.out.println((i + 1) + ". " + lineup[i].getName());
        }
        if (lineup[0] == null)
            System.out.println("Pokemon lineup is empty!");
        else {
            while (choice != 0) {
                System.out.print("Enter number of pokemon to view stats (1-6), or 0 to exit: ");
                choice = sc.nextInt();
                if(choice == 0);
                else if (choice < 1 || choice > 6 || lineup[choice - 1] == null) {
                    System.out.println("Invalid choice!");
                    sc.nextLine();
                }
                else{
                    System.out.println(lineup[choice - 1].getName() + "'s stats are:");
                    lineup[choice - 1].pokeDisplay();
                }
            }

            sc.nextLine();
        }
    }

    public static void viewStorage(int selectedID){
        Trainers trainer = trainerList.get(selectedID);
        ArrayList<Pokemon> storage = new ArrayList<>();
        storage = trainer.getStorage();

        System.out.println("Current Lineup:");
        if(storage.size() != 0){
            for (int i = 0; i < storage.size(); i++) {
                System.out.println((i + 1) + ". " + storage.get(i).getName());
            }
            int choice = 1;
            while (choice != 0) {
                System.out.print("Enter number of the pokemon to view stats, or 0 to exit: ");
                choice = sc.nextInt();
                if(choice == 0);
                else if (choice < 1 || choice > storage.size() || storage.get(choice - 1) == null) {
                    System.out.println("Invalid choice!");
                    sc.nextLine();
                }
                else{
                    System.out.println(storage.get(choice - 1).getName() + "'s stats are:");
                    storage.get(choice - 1).pokeDisplay();
                }
            }
            sc.nextLine();
        }
        else
            System.out.println("Pokemon storage is empty!");

        sc.nextLine();
    }

    public static void addToLineup(int selectedID) {
        System.out.println("Available Pokémon to catch:");
        for (int i = 0; i < pokemonList.size(); i++) {
            System.out.println((i + 1) + ". " + pokemonList.get(i).getName());
        }

        System.out.print("Enter Pokémon number to catch: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > pokemonList.size()) {
            System.out.println("Invalid choice.");
            sc.nextLine();
            return;
        }

        Pokemon original = pokemonList.get(choice - 1);

        Pokemon clone = new Pokemon(
                original.getPokedexNumber(),
                original.getName(),
                original.getType1(),
                original.getType2(),
                original.getBaseLevel(),
                original.getEvolvesFrom(),
                original.getEvolvesTo(),
                original.getEvolutionLevel(),
                new BaseStats(
                        original.getBaseStat().getHp(),
                        original.getBaseStat().getAttack(),
                        original.getBaseStat().getDefense(),
                        original.getBaseStat().getSpeed()
                ),
                original.getMoveSet()
        );

        // Add to lineup if there's space
        Pokemon[] lineup = trainerList.get(selectedID).getLineup();
        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] == null) {
                lineup[i] = clone;
                System.out.println(clone.getName() + " was added to your lineup.");
                sc.nextLine();
                return;
            }
        }

        // Lineup is full — ask to send to storage
        System.out.println("Lineup is full. Send " + clone.getName() + " to storage? (Y/N): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            trainerList.get(selectedID).getStorage().add(clone);
            System.out.println(clone.getName() + " was sent to storage.");
        } else {
            System.out.println(clone.getName() + " was not added.");
        }
    }

    public static void switchPokemon(int selectedID) {
        Trainers trainer = trainerList.get(selectedID);
        Pokemon[] lineup = trainer.getLineup();
        ArrayList<Pokemon> storage = trainer.getStorage();

        viewLineUp(selectedID);

        System.out.print("Select a Pokemon to switch out: ");
        int lineupIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (lineupIndex < 0 || lineupIndex >= lineup.length || lineup[lineupIndex] == null) {
            System.out.println("Invalid choice.");
            sc.nextLine();
            return;
        }

        if (storage.isEmpty()) {
            System.out.println("No Pokémon in storage.");
            sc.nextLine();
            return;
        }

        viewStorage(selectedID);

        System.out.print("Select a Pokémon from storage: ");
        int storageIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (storageIndex < 0 || storageIndex >= storage.size()) {
            System.out.println("Invalid storage Pokémon.");
            sc.nextLine();
            return;
        }

        Pokemon temp = lineup[lineupIndex];
        lineup[lineupIndex] = storage.get(storageIndex);
        storage.set(storageIndex, temp);

        System.out.println("Switch successful.");
    }

    public static void releasePokemon(int selectedID){

        Trainers trainer = trainerList.get(selectedID);
        Pokemon[] lineup = trainer.getLineup();

        viewLineUp(selectedID);

        System.out.print("Select a Pokémon to release: ");
        int choice = sc.nextInt() - 1;
        sc.nextLine();

        if (choice < 0 || choice >= lineup.length || lineup[choice] == null) {
            System.out.println("Invalid slot.");
            sc.nextLine();
            return;
        }


        System.out.println("Released " + lineup[choice].getName() + ".");
        lineup[choice] = null;
        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] == null && i + 1 != lineup.length) {
                lineup[i] = lineup[i + 1];
                lineup[i + 1] = null;
            }
        }
    }

    public static void teachMoves(int selectedID) {

        Trainers trainer = trainerList.get(selectedID);
        Pokemon[] lineup = trainer.getLineup();

        viewLineUp(selectedID);

        System.out.print("Choose Pokémon to teach a move: ");
        int pokeIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (pokeIndex < 0 || pokeIndex >= lineup.length || lineup[pokeIndex] == null) {
            System.out.println("Invalid choice.");
            sc.nextLine();
            return;
        }

        Pokemon target = lineup[pokeIndex];

        System.out.println("Available Moves:");
        for (int i = 0; i < moveSet.size(); i++) {
            System.out.println((i + 1) + ". " + moveSet.get(i).getMoveName());
        }

        System.out.print("Choose a move to teach: ");
        int moveIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (moveIndex < 0 || moveIndex >= moveSet.size()) {
            System.out.println("Invalid move.");
            sc.nextLine();
            return;
        }

        Moves newMove = moveSet.get(moveIndex);

        if (!newMove.getMoveType1().equalsIgnoreCase(target.getType1()) &&
                !newMove.getMoveType1().equalsIgnoreCase(target.getType2()) &&
                !newMove.getMoveType2().equalsIgnoreCase(target.getType1()) &&
                !newMove.getMoveType2().equalsIgnoreCase(target.getType2()) &&
                !newMove.getMoveType1().equalsIgnoreCase("Normal")) {
            System.out.println("Move type not compatible with this Pokémon.");
            sc.nextLine();
            return;
        }

        for (int i = 0; i < 4; i++) {
            if (target.getMoveSet()[i] != null) {
                if (target.getMoveSet()[i].getMoveName().contains(newMove.getMoveName())) {
                    System.out.println(target.getName() + " already knows the move " + newMove.getMoveName() + "!");
                    sc.nextLine();
                    return;
                }
            }
        }


        Moves[] currentMoves = new Moves[4];
        for (int i = 0; i < 4; i++) {
            if (target.getMoveSet()[i] != null) {
                currentMoves[i] = new Moves(target.getMoveSet()[i].getMoveName(), target.getMoveSet()[i].getMoveDesc(), target.getMoveSet()[i].getMoveClassification(), target.getMoveSet()[i].getMoveType1(), target.getMoveSet()[i].getMoveType2());
            }
        }

        for (int i = 0; i < 4; i++) {
            if (currentMoves[i] == null) {
                currentMoves[i] = newMove;
                target.setMoveSet(currentMoves);
                System.out.println("Taught " + newMove.getMoveName() + " to " + target.getName());
                sc.nextLine();
                return;
            }
        }

        System.out.println(target.getName() + " already knows 4 moves.");
        boolean success = false;
        do {
            viewPokemoveSet(selectedID);
            System.out.print("Choose a move to forget: ");
            moveIndex = sc.nextInt() - 1;
            sc.nextLine();

            if (moveIndex < 0 || moveIndex >= target.getMoveSet().length) {
                System.out.println("Invalid move.");
                sc.nextLine();
            }

            else if (target.getMoveSet()[moveIndex].getMoveClassification().contains("HM")) {
                System.out.println("Cannot forget an HM move!");
                sc.nextLine();
            }
            else{
                success = true;
            }

        }while(!success);

        Moves[] newMoves = target.getMoveSet();
        String forgottenMove = newMoves[moveIndex].getMoveName();
        newMoves[moveIndex] = null;

        for (int i = 0; i < newMoves.length; i++) {
            if (newMoves[i] == null && i + 1 != newMoves.length) {
                newMoves[i] = newMoves[i + 1];
                newMoves[i + 1] = null;
            }
        }

        target.setMoveSet(newMoves);

        System.out.println(forgottenMove + " has been forgotten by " + target.getName());
        sc.nextLine();
    }

    public static void forgetMoves(int selectedID){
        Trainers trainer = trainerList.get(selectedID);
        Pokemon[] lineup = trainer.getLineup();

        System.out.println("Trainer's Lineup:");
        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] != null)
                System.out.println((i + 1) + ". " + lineup[i].getName());
        }

        System.out.print("Choose Pokémon to forget a move: ");
        int pokeIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (pokeIndex < 0 || pokeIndex >= lineup.length || lineup[pokeIndex] == null) {
            System.out.println("Invalid choice.");
            sc.nextLine();
            return;
        }

        Pokemon target = lineup[pokeIndex];

        System.out.println("Available Moves:");
        for (int i = 0; i < 4; i++) {
            if(target.getMoveSet()[i] != null){
                System.out.println((i + 1) + ". " + target.getMoveSet()[i].getMoveName());
            }
        }

        System.out.print("Choose a move to forget: ");
        int moveIndex = sc.nextInt() - 1;
        sc.nextLine();

        if (moveIndex < 0 || moveIndex >= target.getMoveSet().length) {
            System.out.println("Invalid move.");
            sc.nextLine();
            return;
        }

        if(target.getMoveSet()[moveIndex].getMoveClassification().contains("HM")){
            System.out.println("Cannot forget an HM move!");
            sc.nextLine();
            return;
        }

        Moves[] newMoves = target.getMoveSet();
        String forgottenMove = newMoves[moveIndex].getMoveName();
        newMoves[moveIndex] = null;

        for(int i = 0; i < newMoves.length; i++){
            if(newMoves[i] == null && i+1 != newMoves.length){
                newMoves[i] = newMoves[i+1];
                newMoves[i+1] = null;
            }
        }

        target.setMoveSet(newMoves);

        System.out.println(forgottenMove + " has been forgotten by " + target.getName());
        sc.nextLine();

    }

    public static void sendToStorage(int selectedID) {
        Pokemon[] lineup = trainerList.get(selectedID).getLineup();
        System.out.println("Current Lineup:");
        boolean hasPokemon = false;

        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] != null) {
                System.out.println((i + 1) + ". " + lineup[i].getName());
                hasPokemon = true;
            }
        }

        if (!hasPokemon) {
            System.out.println("Lineup is empty.");
            sc.nextLine();
            return;
        }

        System.out.print("Choose a Pokémon to send to storage (0 to cancel): ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > 6 || lineup[choice - 1] == null) {
            System.out.println("Invalid choice.");
            sc.nextLine();
            return;
        }

        trainerList.get(selectedID).getStorage().add(lineup[choice - 1]);
        System.out.println(lineup[choice - 1].getName() + " was sent to storage.");
        lineup[choice - 1] = null;
        for (int i = 0; i < lineup.length; i++) {
            if (lineup[i] == null && i + 1 != lineup.length) {
                lineup[i] = lineup[i + 1];
                lineup[i + 1] = null;
            }
        }
        sc.nextLine();
    }

    public static void viewTrainers(){
            System.out.printf("%-10s %-10s %-15s %-8s %-15s %-100s %-15s\n", "Trainer ID", "Name", "Birthdate", "Sex", "Hometown", "Description", "Money");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            for (int i = 0; i < trainersCount; i++) {
                trainerList.get(i).viewTrainers();
            }
    }

}
