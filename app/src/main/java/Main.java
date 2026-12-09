import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Set up user interaction
        Scanner userInput = new Scanner(System.in);

        // Perform role-specific actions
        while (true) {
            // Get the user's role
            System.out.println("What is your role? Enter 'member', 'trainer', 'admin', or 'exit' to quit.");
            String role = userInput.nextLine().toLowerCase();

            // Check if the role is valid
            if (role.equals("member")) {
                // Perform member functions
                Member member = new Member();

                while (true) {
                    // Ask user for the desired function
                    System.out.println("What member function do you want to perform? Enter 'register user', 'manage profile', 'health history', 'class registration', or 'exit' to quit.");
                    String function = userInput.nextLine().toLowerCase();

                    // Perform the function
                    if (function.equals("register user")) {
                        member.userRegistration();
                    } else if (function.equals("manage profile")) {
                        member.profileManagement();
                    } else if (function.equals("health history")) {
                        member.healthHistory();
                    } else if (function.equals("class registration")) {
                        member.groupClassRegistration();
                    } else if (function.equals("exit")) {
                        member.closeConnection();
                        break;
                    } else {
                        System.out.println("That is not a recognized command. Please enter 'register user', 'manage profile', 'health history', 'class registration', or 'exit'.");
                    }

                    System.out.println();
                }
            } else if (role.equals("trainer")) {
                // Perform trainer functions
                Trainer trainer = new Trainer();

                while (true) {
                    // Ask user for the desired function
                    System.out.println("What trainer function do you want to perform? Enter 'set availability', 'lookup member', or 'exit' to quit.");
                    String function = userInput.nextLine().toLowerCase();

                    // Perform the function
                    if (function.equals("set availability")) {
                        trainer.setAvailability();
                    } else if (function.equals("lookup member")) {
                        trainer.memberLookup();
                    } else if (function.equals("exit")) {
                        trainer.closeConnection();
                        break;
                    } else {
                        System.out.println("That is not a recognized command. Please enter 'set availability', 'lookup member', or 'exit'.");
                    }

                    System.out.println();
                }
            } else if (role.equals("admin")) {
                // Perform admin functions
                AdministrativeStaff admin = new AdministrativeStaff();

                while (true) {
                    // Ask user for the desired function
                    System.out.println("What admin function do you want to perform? Enter 'book room', 'manage classes', or 'exit' to quit.");
                    String function = userInput.nextLine().toLowerCase();

                    // Perform the function
                    if (function.equals("book room")) {
                        admin.roomBooking();
                    } else if (function.equals("manage classes")) {
                        admin.classManagement();
                    } else if (function.equals("exit")) {
                        admin.closeConnection();
                        break;
                    } else {
                        System.out.println("That is not a recognized command. Please enter 'book room', 'manage classes', or 'exit'.");
                    }

                    System.out.println();
                }
            } else if (role.equals("exit")) {
                break;
            } else {
                System.out.println("That is not a recognized command. Please enter 'member', 'trainer', 'admin', or 'exit'.");
            }

            System.out.println();
        }
    }
}
