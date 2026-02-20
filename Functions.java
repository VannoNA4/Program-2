
import java.util.*;
import java.io.*;

public class Functions {

    public static void loadData(Map<Integer, ArrayList<String>> TVList){

        try{
            Scanner inFile = new Scanner(new File("./tv.csv"));

            while (inFile.hasNextLine()) {
                String inputRecord = inFile.nextLine();
                String[] parts = inputRecord.split(",", 3);

                try{
                   

                    int duration = Integer.parseInt(parts[0].trim());
                    String showName = parts[1].replace("\"", "").trim();

                    TVList.putIfAbsent(duration, new ArrayList<>());
                    TVList.get(duration).add(showName);

                } catch (Exception e) {
                    System.out.println("Error in input record");
                }
            }
            inFile.close();

        } catch (Exception e) {
            System.out.println("File not found.");
        }
       

    }

    // Pre: Scanner is open
    // Post: Returns valid menu choice
    public static String getMenuItem(Scanner input) {

        System.out.println("\nACTIONS FOR TV SHOW MAP");
        System.out.println("A: Add a Show");
        System.out.println("D: Delete a Show");
        System.out.println("K: Prnt All Keys (Durations) to Report");
        System.out.println("P: Print Map Listing to Report");
        System.out.println("S: Print Specific Key (Duration) Listing to Report");
        System.out.println("Q: Quit");

        System.out.println("Please enter your choice: ");
        String choice = input.nextLine().toUpperCase().trim();

        while (!(choice.equals("A") || choice.equals("D") || 
                choice.equals("K") || choice.equals("P") ||
                choice.equals("S") || choice.equals("Q"))) {

            System.out.print("You entered an invalid value. Please enter a valid choice: ");
            choice = input.nextLine().toUpperCase().trim();

                }

                return choice;
    }

    //Pre: map exists
    //Post: show is added to map and written to report
    public static void addShow(Map<Integer, ArrayList<String>> map,
        Scanner input, PrintWriter out) {

            int duration = -1;

            while (true) {
                try{
                    System.out.print("Enter duration: ");
                    duration = Integer.parseInt(input.nextLine());
                    break;

                } catch (Exception e) {
                    System.out.println("Error: invalid duration. Enter again.");
                }
            }

            System.out.print("Enter name of the show: ");
            String show = input.nextLine();

            map.putIfAbsent(duration, new ArrayList<>());
            map.get(duration).add(show);

            System.out.println("A: This new show was added to the map: "
                + show + " with the duration of " + duration + " years.");
            out.println("A: This new show was added to the map: "
                + show + " with the duration of " + duration + " years.");
            


        }

        //Pre: map exists
        //Post: show is removed if it is present
        public static void deleteShow(Map<Integer, ArrayList<String>> map, 
            Scanner input, PrintWriter out) {

            System.out.print("Enter show name: ");
            String show = input.nextLine();

            boolean found = false;

            for (Integer key : map.keySet()) {
                if (map.get(key).remove(show)) {
                    found = true;

                    System.out.println("D: Deleted " + show + " from the map.");
                    out.println("D: Deleted " + show + " from the map.");
                    break;
                }
            }

            if (!found) {
                System.out.println("D: Unable to delete " + show + ". Item is not in the map");
            }
         }
        
        //Pre: map exists
        //Post: keys written to the report file
        public static void printKeys(Map<Integer, ArrayList<String>> map, 
            PrintWriter out) {

                for (Integer key : map.keySet()) {
                    out.println(key);
                }

                
                System.out.println("Key listing was printed to report file");
            }

        //Pre: map exists
        //Post: map listing is written to the report file
        public static void printMap(Map<Integer, ArrayList<String>> map, PrintWriter out) {

            for (Integer key : map.keySet()) {
                for (String show : map.get(key)) {
                    out.println(key + " : " + show);
                }
            }

            
            System.out.println("Map listing was printed to report file");
        }

        //Pre: map exists
        //Post: specific key listing was written to report
        public static void printSpecific(Map<Integer, ArrayList<String>> map, 
            Scanner input, PrintWriter out) {

            int duration;

            try{
                System.out.print("Enter duration: ");
                duration = Integer.parseInt(input.nextLine());
            }
            catch (Exception e) {
                System.out.println("Invlaid duration");
                return;
            }

            if (map.containsKey(duration)) {
                for (String show : map.get(duration)) {
                    out.println(show);
                }

                System.out.println("Shows with duration " + duration +
                    " were written to the report file.");
                
            }
            else {
                System.out.println("No shows found with that duration.");
            }


         }
        
        
        
    
}