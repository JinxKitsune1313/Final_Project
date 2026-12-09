import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Member extends DBInteraction {
    // Constructor
    public Member() {
        super();
    }

    // User registration
    public void userRegistration() {
        try {
            // Get member data
            Scanner userInput = new Scanner(System.in);

            System.out.println("Enter first name.");
            String firstName = userInput.nextLine();
            if (firstName.equals("")) firstName = null;

            System.out.println("Enter last name.");
            String lastName = userInput.nextLine();
            if (lastName.equals("")) lastName = null;

            System.out.println("Enter date of birth (YYYY-MM-DD).");
            Date dob = Date.valueOf(userInput.nextLine());

            System.out.println("Enter gender.");
            String gender = userInput.nextLine();
            if (gender.equals("")) gender = null;

            System.out.println("Enter email.");
            String email = userInput.nextLine();

            // Check the email is a valid email
            if (!email.contains("@") || email.lastIndexOf(".") < email.indexOf("@")) {
                System.out.println("Invalid email entered. Member cannot be registered.");
                return;
            }

            // Insert member data
            // Insert into the memberInfo table
            String insertStatement = "INSERT INTO memberInfo (email, firstName, lastName, dob, gender) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {
                // Put the given values into the insert statement
                preparedStatement.setString(1, email);
                preparedStatement.setString(2, firstName);
                preparedStatement.setString(3, lastName);
                preparedStatement.setDate(4, dob);
                preparedStatement.setString(5, gender);

                // Execute the insert
                preparedStatement.executeUpdate();
            }

            // Insert into the member table
            insertStatement = "INSERT INTO member (email) VALUES (?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {
                // Put the given values into the insert statement
                preparedStatement.setString(1, email);

                // Execute the insert
                preparedStatement.executeUpdate();
                System.out.println("New member registered successfully.");
            }
            catch (Exception e) {
                // Remove the member from the memberInfo table
                String deleteStatement = "DELETE FROM memberInfo WHERE email = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(deleteStatement)) {
                    // Put the given values into the delete statement
                    preparedStatement.setString(1, email);

                    // Execute the delete
                    preparedStatement.executeUpdate();
                }

                throw e;
            }
        }
        catch (Exception e) {
            System.out.println("Member could not be registered, the following error occurred: " + e);
        }
    }

    // Profile management
    public void profileManagement() {
        try {
            // Get desired update type
            Scanner userInput = new Scanner(System.in);

            System.out.println("What do you want to update? Enter 'personal info', 'fitness goals', or 'health metrics'.");
            String updateType = userInput.nextLine().toLowerCase();

            if (updateType.equals("personal info")) {
                // Get current member
                System.out.println("Enter old email.");
                String oldEmail = userInput.nextLine();

                // Get new personal details
                System.out.println("Enter new first name.");
                String firstName = userInput.nextLine();
                if (firstName.equals("")) firstName = null;

                System.out.println("Enter new last name.");
                String lastName = userInput.nextLine();
                if (lastName.equals("")) lastName = null;

                System.out.println("Enter new date of birth (YYYY-MM-DD).");
                Date dob = Date.valueOf(userInput.nextLine());

                System.out.println("Enter new gender.");
                String gender = userInput.nextLine();
                if (gender.equals("")) gender = null;

                System.out.println("Enter new email.");
                String email = userInput.nextLine();

                // Check the email is a valid email
                if (!email.contains("@") || email.lastIndexOf(".") < email.indexOf("@")) {
                    System.out.println("Invalid email entered. Could not update profile.");
                    return;
                }

                // Update personal details
                String updateStatement = "UPDATE memberInfo SET firstName = ?, lastName = ?, dob = ?, gender = ?, email = ? WHERE email = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(updateStatement)) {
                    // Put the given values into the update statement
                    preparedStatement.setString(1, firstName);
                    preparedStatement.setString(2, lastName);
                    preparedStatement.setDate(3, dob);
                    preparedStatement.setString(4, gender);
                    preparedStatement.setString(5, email);
                    preparedStatement.setString(6, oldEmail);

                    // Execute the update
                    preparedStatement.executeUpdate();
                    System.out.println("Personal info updated successfully.");
                }
            } else if (updateType.equals("fitness goals")) {
                // Get desired change
                System.out.println("What do you want to do? Enter 'update goal', 'delete goal', or 'add goal'.");
                String change = userInput.nextLine().toLowerCase();

                if (change.equals("update goal")) {
                    // Get member id
                    System.out.println("Enter your id.");
                    int id = userInput.nextInt();
                    userInput.nextLine(); // Clear away leftover data

                    // Get current goal
                    System.out.println("Enter the current goal.");
                    String goalType = userInput.nextLine();

                    // Get new target value
                    System.out.println("Enter the new target value.");
                    String targetValue = userInput.nextLine();

                    // Update goal
                    String updateStatement = "UPDATE fitnessGoal SET targetValue = ? WHERE mid = ? AND goalType = ?";
                    try (PreparedStatement preparedStatement = connection.prepareStatement(updateStatement)) {
                        // Put the given values into the update statement
                        preparedStatement.setString(1, targetValue);
                        preparedStatement.setInt(2, id);
                        preparedStatement.setString(3, goalType);

                        // Execute the update
                        preparedStatement.executeUpdate();
                        System.out.println("Fitness goal updated successfully.");
                    }
                } else if (change.equals("delete goal")) {
                    // Get member id
                    System.out.println("Enter your id.");
                    int id = userInput.nextInt();
                    userInput.nextLine(); // Clear away leftover data

                    // Get current goal
                    System.out.println("Enter the current goal.");
                    String goalType = userInput.nextLine();

                    // Delete goal
                    String deleteStatement = "DELETE FROM fitnessGoal WHERE mid = ? AND goalType = ?";
                    try (PreparedStatement preparedStatement = connection.prepareStatement(deleteStatement)) {
                        // Put the given values into the delete statement
                        preparedStatement.setInt(1, id);
                        preparedStatement.setString(2, goalType);

                        // Execute the delete
                        preparedStatement.executeUpdate();
                        System.out.println("Fitness goal deleted successfully.");
                    }
                } else if (change.equals("add goal")) {
                    // Get member id
                    System.out.println("Enter your id.");
                    int id = userInput.nextInt();
                    userInput.nextLine(); // Clear away leftover data

                    // Get new fitness goal
                    System.out.println("Enter the goal.");
                    String goalType = userInput.nextLine();

                    System.out.println("Enter the target value.");
                    String targetValue = userInput.nextLine();

                    // Insert new fitness goal
                    String insertStatement = "INSERT INTO fitnessGoal (mid, goalType, targetValue) VALUES (?, ?, ?)";
                    try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {
                        // Put the given values into the insert statement
                        preparedStatement.setInt(1, id);
                        preparedStatement.setString(2, goalType);
                        preparedStatement.setString(3, targetValue);

                        // Execute the insert
                        preparedStatement.executeUpdate();
                        System.out.println("Fitness goal added successfully.");
                    }
                } else {
                    System.out.println("That is not a recognized command. Could not update profile.");
                }
            } else if (updateType.equals("health metrics")) {
                // Get member id
                System.out.println("Enter your id.");
                int id = userInput.nextInt();
                userInput.nextLine(); // Clear away leftover data

                // Get new health metrics
                String cols = "(mid";
                String values = "(?";

                System.out.println("Enter your height.");
                String heightS = userInput.nextLine();
                Float height;
                if (heightS.equals("")) {
                    height = null;
                } else {
                    height = Float.parseFloat(heightS);
                    cols += ", height";
                    values += ", ?";
                }

                System.out.println("Enter your weight.");
                String weightS = userInput.nextLine();
                Float weight;
                if (weightS.equals("")) {
                    weight = null;
                } else {
                    weight = Float.parseFloat(weightS);
                    cols += ", weight";
                    values += ", ?";
                }

                System.out.println("Enter your heart rate.");
                String heartRateS = userInput.nextLine();
                Integer heartRate;
                if (heartRateS.equals("")) {
                    heartRate = null;
                } else {
                    heartRate = Integer.parseInt(heartRateS);
                    cols += ", heartRate";
                    values += ", ?";
                }

                cols += ")";
                values += ")";

                // Insert new health metrics
                String insertStatement = "INSERT INTO healthMetric " + cols + " VALUES " + values;
                try (PreparedStatement preparedStatement = connection.prepareStatement(insertStatement)) {
                    // Put the given values into the insert statement
                    int index = 1;
                    preparedStatement.setInt(index++, id);

                    if (height != null) {
                        preparedStatement.setFloat(index++, height);
                    }

                    if (weight != null) {
                        preparedStatement.setFloat(index++, weight);
                    }

                    if (heartRate != null) {
                        preparedStatement.setInt(index, heartRate);
                    }

                    // Execute the insert
                    preparedStatement.executeUpdate();
                    System.out.println("Health metrics added successfully.");
                }
            } else {
                System.out.println("That is not a recognized command. Could not update profile.");
            }
        }
        catch (Exception e) {
            System.out.println("Could not update profile, the following error occurred: " + e);
        }
    }

    // Health history
    public void healthHistory() {
        try {
            // Get current member
            Scanner userInput = new Scanner(System.in);

            System.out.println("Enter your id.");
            int id = userInput.nextInt();
            userInput.nextLine(); // Clear away leftover data

            // Display health history
            String selectStatement = "SELECT date, time, height, weight, heartRate FROM healthMetric WHERE mid = ? ORDER BY date DESC, time DESC";
            try (PreparedStatement preparedStatement = connection.prepareStatement(selectStatement)) {
                // Put the given values into the select statement
                preparedStatement.setInt(1, id);

                // Execute the select
                ResultSet healthHistory = preparedStatement.executeQuery();

                // Display the health history
                boolean hasHistory = false;
                while (healthHistory.next()) {
                    hasHistory = true;
                    System.out.println("Date: " + healthHistory.getDate("date"));
                    System.out.println("Time: " + healthHistory.getTime("time"));

                    // Only display values that were entered
                    if (healthHistory.getFloat("height") > 0) {
                        System.out.println("Height: " + healthHistory.getFloat("height") + "cm");
                    }

                    if (healthHistory.getFloat("weight") > 0) {
                        System.out.println("Weight: " + healthHistory.getFloat("weight") + "kg");
                    }

                    if (healthHistory.getInt("heartRate") > 0) {
                        System.out.println("Heart rate: " + healthHistory.getInt("heartRate") + "bpm");
                    }

                    System.out.println();
                }

                if (!hasHistory) {
                    System.out.println("No health history exists.");
                }
            }
        }
        catch (Exception e) {
            System.out.println("Could not get health history, the following error occurred: " + e);
        }
    }

    // Group class registration
    public void groupClassRegistration() {
        // Display available classes
        // Get current member
        // Register member in chosen class
    }
}
