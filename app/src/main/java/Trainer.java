import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Trainer extends DBInteraction {
    // Constructor
    public Trainer() {
        super();
    }

    // Set availability
    public void setAvailability() {
        // Get current trainer
        // Get availability type
        // Insert new availability
    }

    // Member lookup
    public void memberLookup() {
        // Get member name
        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter member's first name.");
        String firstName = userInput.nextLine().toLowerCase();

        System.out.println("Enter member's last name.");
        String lastName = userInput.nextLine().toLowerCase();

        // Display matching members' current goals and last health metric
        try {
            // Get all matching members
            String selectStatement = "SELECT id FROM member JOIN memberInfo ON member.email = memberInfo.email WHERE LOWER(firstName) = ? AND LOWER(lastName) = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(selectStatement)) {
                // Put the given values into the select statement
                preparedStatement.setString(1, firstName);
                preparedStatement.setString(2, lastName);

                // Execute the select
                ResultSet memberIds = preparedStatement.executeQuery();

                // Display current goals and last health metric for each found member
                int count = 1;
                while (memberIds.next()) {
                    System.out.println("Member result " + count++);
                    System.out.println();

                    // Display current goals
                    System.out.println("Current goals:");

                    selectStatement = "SELECT goalType, targetValue FROM fitnessGoal WHERE mid = ?";
                    try (PreparedStatement goalsPreparedStatement = connection.prepareStatement(selectStatement)) {
                        // Put the id into the select statement
                        goalsPreparedStatement.setInt(1, memberIds.getInt("id"));

                        // Execute the select
                        ResultSet currentGoals = goalsPreparedStatement.executeQuery();

                        // Display the goals
                        while (currentGoals.next()) {
                            System.out.println(currentGoals.getString("goalType") + ": " + currentGoals.getString("targetValue"));
                        }
                    }

                    System.out.println();

                    // Display last health metric
                    System.out.println("Last health metric:");

                    selectStatement = "SELECT * FROM healthMetric WHERE mid = ? ORDER BY date DESC, time DESC LIMIT 1";
                    try (PreparedStatement metricsPreparedStatement = connection.prepareStatement(selectStatement)) {
                        // Put the id into the select statement
                        metricsPreparedStatement.setInt(1, memberIds.getInt("id"));

                        // Execute the select
                        ResultSet lastHealthMetric = metricsPreparedStatement.executeQuery();

                        // Display the health metric
                        while (lastHealthMetric.next()) {
                            System.out.println("Date: " + lastHealthMetric.getDate("date"));
                            System.out.println("Time: " + lastHealthMetric.getTime("time"));

                            // Only display values that were entered
                            if (lastHealthMetric.getFloat("height") > 0) {
                                System.out.println("Height: " + lastHealthMetric.getFloat("height") + "cm");
                            }

                            if (lastHealthMetric.getFloat("weight") > 0) {
                                System.out.println("Weight: " + lastHealthMetric.getFloat("weight") + "kg");
                            }

                            if (lastHealthMetric.getInt("heartRate") > 0) {
                                System.out.println("Heart rate: " + lastHealthMetric.getInt("heartRate") + "bpm");
                            }
                        }
                    }

                    System.out.println();
                }

                if (count == 1) {
                    System.out.println("No members by that name were found.");
                }
            }
        }
        catch (Exception e) {
            System.out.println("Could not lookup members, the following error occurred: " + e);
        }
    }
}
