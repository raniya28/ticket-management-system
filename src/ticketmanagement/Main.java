package ticketmanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TicketService service = new TicketService();

        while (true) {

            System.out.println("\n---- Ticket Management System ----");
            System.out.println("1. Create Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Update Ticket Status");
            System.out.println("4. Delete Ticket");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                service.createTicket();
                break;

            case 2:
                service.viewTickets();
                break;

            case 3:
                service.updateTicketStatus();
                break;

            case 4:
                service.deleteTicket();
                break;

            case 5:
                System.exit(0);
            }
        }
    }
}