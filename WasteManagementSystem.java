import java.sql.*;
import java.util.*;
public class WasteManagementSystem {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("---- Waste Management Suggestion System ----");

        System.out.print("Enter daily Plastic waste (in grams): ");
        int plastic = in.nextInt();

        System.out.print("Enter daily Food waste (in grams): ");
        int food = in.nextInt();

        System.out.print("Enter daily Paper waste (in grams): ");
        int paper = in.nextInt();

        // Generate suggestion
        String suggestion = getSuggestion(plastic, food, paper);
        System.out.println("\nSuggestion: " + suggestion);

        // Save to DB
        saveToDatabase(plastic, food, paper, suggestion);

        System.out.println("\nData saved successfully into MySQL!");
        System.out.println("-------------------------------------------");
    }

    // Suggestion logic
    public static String getSuggestion(int plastic, int food, int paper) {
        if (plastic > 500) {
            return "High plastic use! Try reusable bags and bottles.";
        } else if (food > 700) {
            return "Too much food waste! Cook smaller portions.";
        } else if (paper > 400) {
            return "Reduce paper usage! Shift to digital notes.";
        } else {
            return "Great! Your daily waste is eco-friendly.";
        }
    }

    // Save to MySQL
    public static void saveToDatabase(int plastic, int food, int paper, String suggestion) {
        String url = "jdbc:mysql://localhost:3306/waste_management";
        String username = "root";        
        String password = "Ragavi@123";            

        try {
            // MySQL Connector 9.5.0 Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO waste_data(plastic, food, paper, suggestion) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, plastic);
            pst.setInt(2, food);
            pst.setInt(3, paper);
            pst.setString(4, suggestion);

            pst.executeUpdate();

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
