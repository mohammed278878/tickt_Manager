
package mainapp;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        TicketController ticketController = new TicketController();
        StadiumController stadiumController = new StadiumController();

        while (true) {
            System.out.println("\n===== Stadium & Ticket System =====");
            System.out.println("1. Add Stadium");
            System.out.println("2. View Stadiums");
            System.out.println("3. Add Ticket");
            System.out.println("4. View Tickets");
            System.out.println("5. Update Ticket");
            System.out.println("6. Delete Ticket");
            System.out.println("7. Search Ticket");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choiceLine = input.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceLine);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number for choice.");
                continue;
            }

            switch (choice) {
                case 1: // Add Stadium
                    System.out.print("Enter The name of The Stadium: ");
                    String stadiumName = input.nextLine();

                    System.out.print("Enter The stadium Website: ");
                    String stadiumWebsite = input.nextLine();

                    System.out.print("Enter The Stadium capacity: ");
                    int stadiumCapacity;
                    try {
                        stadiumCapacity = Integer.parseInt(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid capacity. Must be an integer. Stadium not added.");
                        break;
                    }

                    Stadium newStadium = new Stadium(stadiumName, stadiumCapacity, stadiumWebsite);
                    stadiumController.addStadium(newStadium);

                    System.out.println("Stadium added successfully!");
                    System.out.println("Stadium name: " + stadiumName);
                    System.out.println("Stadium Website: " + stadiumWebsite);
                    System.out.println("Stadium capacity: " + stadiumCapacity);
                    break;

                case 2: // View Stadiums
                    


List<Stadium> stadiums = stadiumController.getAllStadiums();
if (stadiums.isEmpty()) {
    System.out.println("No stadiums available.");
} else {
    System.out.println("\n=== Stadiums ===");
    for (Stadium s : stadiums) {
        System.out.println(s);
    }
}                  break;

                case 3: // Add Ticket
                    System.out.print("Ticket Name: ");
                    String tName = input.nextLine();

                    System.out.print("Ticket Number: ");
                    String tNumber = input.nextLine();

                    System.out.print("Stadium Name: ");
                    String tStadium = input.nextLine();

                    System.out.print("Seat Number: ");
                    String tSeat = input.nextLine();

                    System.out.print("Price: ");
                    double tPrice;
                    try {
                        tPrice = Double.parseDouble(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price. Ticket not added.");
                        break;
                    }

                    Ticket ticket = new Ticket(tName, tNumber, tStadium, tSeat, tPrice);
                    ticketController.addTicket(ticket);
                    System.out.println("Ticket added successfully!");
                    break;

                case 4: // View Tickets
                    if (ticketController.getAllTickets().isEmpty()) {
                        System.out.println("No tickets available.");
                    } else {
                        System.out.println("\n=== Tickets ===");
                        for (Ticket t : ticketController.getAllTickets()) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 5: // Update Ticket
    System.out.print("Enter Ticket Number to Update: ");
    String updNumber = input.nextLine();

    Ticket existing = ticketController.searchTicket(updNumber);

    if (existing == null) {
        System.out.println("Ticket not found! Cannot update.");
        break;
    }

    System.out.print("New Ticket Name: ");
    String newName = input.nextLine();

    System.out.print("New Stadium Name: ");
    String updatedStadium = input.nextLine();

    System.out.print("New Seat Number: ");
    String newSeat = input.nextLine();

    System.out.print("New Price: ");
    double newPrice;
    try {
        newPrice = Double.parseDouble(input.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Invalid price! Update cancelled.");
        break;
    }

    Ticket updatedTicket = new Ticket(newName, updNumber, newSeat, updatedStadium, newPrice);
    ticketController.updateTicket(updNumber, updatedTicket);
    System.out.println("Ticket updated successfully!");
    break;

                case 6: // Delete Ticket
                    System.out.print("Enter Ticket Number to Delete: ");
                    String delNumber = input.nextLine();
                    Ticket toDelete = ticketController.searchTicket(delNumber);
                    if (toDelete == null) {
                        System.out.println("Ticket not found. Nothing deleted.");
                        break;
                    }
                    ticketController.deleteTicket(delNumber);
                    System.out.println("Ticket deleted successfully!");
                    break;

                case 7: // Search Ticket
                    System.out.print("Enter Ticket Number to Search: ");
                    String searchNumber = input.nextLine();
                    Ticket found = ticketController.searchTicket(searchNumber);
                    if (found != null) System.out.println(found);
                    else System.out.println("Ticket not found!");
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    input.close(); // إغلاق الـScanner بأمان عند الخروج
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}