import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) {

        System.out.println("Welcome to Program 2: Maps");

        Map<Integer, ArrayList<String>> TVList = new TreeMap<>();

        Scanner input = new Scanner(System.in);

        try{
            PrintWriter out = new PrintWriter(new FileWriter("report.txt"), true);

            Functions.loadData(TVList);

            String menuItem = Functions.getMenuItem(input);

            while (!menuItem.equals("Q")) {

                if (menuItem.equals("A"))
                    Functions.addShow(TVList, input, out);

                else if (menuItem.equals("D"))
                    Functions.deleteShow(TVList, input, out);

                else if (menuItem.equals("K"))
                    Functions.printKeys(TVList, out);

                else if (menuItem.equals("P"))
                    Functions.printMap(TVList, out);

                else if (menuItem.equals("S"))
                    Functions.printSpecific(TVList, input, out);

                menuItem = Functions.getMenuItem(input);

            }

            input.close();
            out.close();

        } catch (Exception e) {
            System.out.println("An error occurred.");
        }

       
 }
    }