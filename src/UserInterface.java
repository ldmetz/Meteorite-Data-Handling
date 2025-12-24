import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.google.gson.Gson;

public class UserInterface {
    public void go(){
        int choice = -1;
        System.out.println("Welcome to the NASA Meteorite Tracking Database.");
        Scanner scnr = new Scanner(System.in);
        Meteorite[] meteorites = new Meteorite[0];

        while(choice != 0){
            System.out.println();
            displayMenu();
            choice = getPositiveInt(scnr, 8);
            switch(choice){
                case 0:
                    break;
                case 1:{
                    System.out.print("Enter a JSON file name or press <Enter> to accept the default (data/NASA_Meteorite.json): ");
                    String fName = scnr.nextLine();

                    if(fName.length() == 0){
                        fName = "data/NASA_Meteorite.json";
                    }
                    
                    try{
                        String fData = Files.readString(Path.of(fName));
                        Gson gson = new Gson();
                        meteorites = gson.fromJson(fData, Meteorite[].class);
                        System.out.println(meteorites.length + " records processed.");
                    }
                    catch(IOException e){
                        System.out.println("File input failed. " + e.getMessage());
                    }
                    break;
                }

                case 2:{
                    System.out.println("Meteor data:\n");
                    for(Meteorite m : meteorites){
                        System.out.println(m.display());
                    }
                    break;
                }

                case 3:{
                    try(ObjectOutputStream ofStream = new ObjectOutputStream(new FileOutputStream("data/meteorites.bin"))){
                        ofStream.writeObject(meteorites);
                        System.out.println("Export successful");
                    }
                    catch(IOException e){
                        System.out.println("Export failed. " + e.getMessage());
                    }
                    break;
                }

                case 4:{
                    System.out.print("Enter the name of the meteorite: ");
                    String meteoriteName = scnr.nextLine();
                    Meteorite meteorite = Stream.of(meteorites)
                        .filter(m -> m.getName().equalsIgnoreCase(meteoriteName))
                        .findFirst()
                        .orElse(null);
                    if(meteorite == null){
                        System.out.println("No meteorite named " + meteoriteName + " exists in the data.");
                    }
                    else{
                        System.out.println(meteorite.display());
                    }
                    break;
                }

                case 5:{
                    System.out.print("Enter the ID of the meteorite: ");
                    String meteoriteID = getPositiveInt(scnr, Integer.MAX_VALUE) + "";
                    Meteorite meteorite = Stream.of(meteorites)
                        .filter(m -> m.getID().equals(meteoriteID))
                        .findFirst()
                        .orElse(null);
                    if(meteorite == null){
                        System.out.println("No meteorite with ID " + meteoriteID + " exists in the data.");
                    }
                    else{
                        System.out.println(meteorite.display());
                    }
                    break;
                }

                case 6:{
                    System.out.print("How many of the largest meteorites do you want to see? ");
                    int numMeteorites = getPositiveInt(scnr, meteorites.length);
                    System.out.println("\nLargest " + numMeteorites + " meteorites:");

                    Stream.of(meteorites)
                        .filter(m -> m.getMass() != null)
                        .sorted((a,b) -> (int) (Double.parseDouble(b.getMass()) - Double.parseDouble(a.getMass())))
                        .limit(numMeteorites)
                        .forEach(m -> System.out.println(m.display()));
                    break;
                }

                case 7:{
                    System.out.print("How many of the most recent meteorites do you want to see? ");
                    int numMeteorites = getPositiveInt(scnr, meteorites.length);
                    System.out.println("\nLast " + numMeteorites + " meteorites:");

                    Stream.of(meteorites)
                        .filter(m -> m.getYear() != null)
                        .sorted((a,b) -> Integer.parseInt(b.getYear().substring(0,4)) 
                            - Integer.parseInt(a.getYear().substring(0,4)))
                        .limit(numMeteorites)
                        .forEach(m -> System.out.println(m.display()));
                    break;
                }

                case 8:{
                    System.out.println("\nMeteorite Classes:");
                    System.out.println("Count  Classification");
                    System.out.println("=====  ==============");

                    Stream.of(meteorites)
                        .map(Meteorite::getRecclass)
                        .collect(Collectors.groupingBy(c -> c,
                            Collectors.counting()))
                        .entrySet()
                        .stream()
                        .sorted((a,b) -> (int) (b.getValue() - a.getValue()))
                        .forEach(e -> System.out.printf("%5d  %s\n", e.getValue(), e.getKey()));
                    break;
                }

                default:
                    break;
            }
        }
    }

    public static void displayMenu(){
        System.out.println("Here's the menu of choices - ");
        System.out.println("  0) Quit");
        System.out.println("  1) Import meteorite data from a JSON file");
        System.out.println("  2) Display the meteorite data");
        System.out.println("  3) Export the meteorite data to a file");
        System.out.println("  4) Find a meteorite by name");
        System.out.println("  5) Find a meteorite by ID");
        System.out.println("  6) List the largest meteorites");
        System.out.println("  7) List the most recent meteorites by year");
        System.out.println("  8) List the meteorite classes");
        System.out.print("Enter your choice: ");
    }

    public static int getPositiveInt(Scanner scnr, int max){
        int num = -1;
        while(num < 0 || num > max){
            while(!scnr.hasNextInt()){
                System.out.print("You must enter an integer value: ");
                scnr.next();
            }
            num = scnr.nextInt();
            scnr.nextLine();
            if(num >= 0 && num <= max){
                return num;
            }
            System.out.print("The number must be between 0 and " + max + ": ");
        }
        return 0;
    }

    public static void main(String[] args) throws Exception {
        UserInterface UI = new UserInterface();
        UI.go();
    }
}
