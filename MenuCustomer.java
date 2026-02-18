import java.util.ArrayList;
import java.util.Scanner;

public class MenuCustomer {


    public static void main(String[] args) throws InterruptedException {

        //Declaration
        Scanner inputSr = new Scanner(System.in);
        boolean mainMenuRunning = true;
        //boolean adminMenuRunning = true;
        ArrayList<Integer> ticketNumbers = new ArrayList<>();
        ArrayList<String> descriptions = new ArrayList<>();
        ArrayList<String> priorities = new ArrayList<>();

        //input
        while (mainMenuRunning) {// when use "mainMenuRunning" its mean always array run
            System.out.println(" please select:\n [1] Customer Operations\n [2] Admin Operations\n [3]  Exit");
            int userChoice = Integer.parseInt(inputSr.nextLine());

            //Customer Operations menu
            if (userChoice == 1) {
                System.out.print(" Redirects to Customer Operations menu");
                System.out.println(" please select your operation:\n [1] Create Ticket\n [2] Back to Main Menu");

                //for customer
                int subUserChoice = Integer.parseInt(inputSr.nextLine());
                if (subUserChoice == 1) {
                    System.out.print(" Enter your ticket Number: ");
                    int ticketNumber = Integer.parseInt(inputSr.nextLine());

                    System.out.print(" Enter your ticket description: ");
                    String description = inputSr.nextLine();
                    //Array for priorities
                    System.out.print(" Enter the priority: ");
                    String priority = inputSr.nextLine();

                    //if the customer press enter without specify priority will have MEDIUM by default
                    if (priority.isEmpty()) {
                        priority = "MEDIUM";

                        // this will add them in ordered :Number, then Description, then Priority
                        ticketNumbers.add(ticketNumber);
                        descriptions.add(description);
                        priorities.add(priority);

                        System.out.println(" Ticket created successfully!");
                    }
                }
            }
            //this part for the admin
            else if (userChoice == 2) {
                System.out.println(" Enter the pin correctly: ");
                int pin = Integer.parseInt(inputSr.nextLine());
                if (pin == 12345) {
                    // when use "mainMenuRunning" its mean always array run
                    System.out.println(" Now you can access the menu: ");
                    System.out.println(" please select your operation:\n [1] View Ticket\n [2] Update Ticket\n [3] Back to Main Menu ");                        // int userChoice = Integer.parseInt(inputSr.nextLine());

                    //if choice viewing ticket
                    int adminChoice = Integer.parseInt(inputSr.nextLine());
                    if (adminChoice == 1) {
                        System.out.print(" Enter your ticket Number: ");
                        for (int i = 0; i < ticketNumbers.size(); i++) {
                            System.out.println("Number: " + ticketNumbers.get(i) +
                                    " | description: " + descriptions.get(i) +
                                    " | Priority: " + priorities.get(i));
                        }
                    }
                    //if choice updating ticket
                    else if (adminChoice == 2) {
                        System.out.print(" Enter your ticket Number to update: ");
                        int searchId = Integer.parseInt(inputSr.nextLine());

                        boolean found = false;
                        //change to i++
                        for (int i = 0; i < ticketNumbers.size(); i++) {
                            if (ticketNumbers.get(i).equals(searchId)) {
                                System.out.print(" Enter your new descriptions: ");
                                String update = inputSr.nextLine();

                                //update i not not i+1
                                descriptions.set(i, update);
                                System.out.print(" Update Successful");
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println(" Ticket number not found");
                    }
                }

            } else {
                System.out.println(" Exiting the application. Goodbye!");
                mainMenuRunning = false;
            }
        }
    }


}

