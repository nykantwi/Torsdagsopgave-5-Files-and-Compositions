package Task2;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Cafe {
    private ArrayList<String>coffeeMenu  = new ArrayList<>();
   // private String coffeeMenu;

    public String getName(){
        return  coffeeMenu.get(0);
    }

    public ArrayList<String> getCoffeeMenu() {
        return coffeeMenu;
    }

    public void loadMenuData(){
        try {
            File file = new File("coffee.txt");
            Scanner scan = new Scanner(file);
            while(scan.hasNextLine()){
                coffeeMenu .add(scan.nextLine());
            }
        } catch(FileNotFoundException e){
            System.out.println("File not found. Check path and filename");
        }
    }
}

