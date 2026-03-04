package ticketmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.Statement;
import java.sql.ResultSet;

public class TicketService {

    Scanner sc = new Scanner(System.in);

    public void createTicket() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter issue description:");
            String description = sc.nextLine();

            System.out.println("Enter priority (Low/Medium/High):");
            String priority = sc.nextLine();

            String status = "Open";

            String query = "INSERT INTO tickets(issue_description, priority, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, description);
            ps.setString(2, priority);
            ps.setString(3, status);

            ps.executeUpdate();

            System.out.println("Ticket created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }public void viewTickets() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM tickets";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\nTicket List:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("ticket_id") + " | " +
                        rs.getString("issue_description") + " | " +
                        rs.getString("priority") + " | " +
                        rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    public void updateTicketStatus() {

        try {

            Connection con = DBConnection.getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Ticket ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Status (Open/In Progress/Resolved):");
            String status = sc.nextLine();

            String query = "UPDATE tickets SET status=? WHERE ticket_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Ticket status updated successfully");
            else
                System.out.println("Ticket not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteTicket() {

        try {

            Connection con = DBConnection.getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Ticket ID to delete:");
            int id = sc.nextInt();

            String query = "DELETE FROM tickets WHERE ticket_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Ticket deleted successfully");
            else
                System.out.println("Ticket not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}