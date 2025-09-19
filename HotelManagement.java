import java.util.Scanner;

class Booking {
    int roomNo;
    String guestName;
    int days;
    double rentPerDay;
}

public class HotelManagement {
    Booking bookings[] = new Booking[100];
    int count = 0;

    // Add Booking
    public void addBooking(Scanner sc) {
        Booking b = new Booking();

        System.out.println("Enter Room Number:");
        b.roomNo = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Guest Name:");
        b.guestName = sc.nextLine();

        System.out.println("Enter Number of Days:");
        b.days = sc.nextInt();

        System.out.println("Enter Rent Per Day:");
        b.rentPerDay = sc.nextDouble();

        bookings[count] = b;
        count++;
        System.out.println("****** Booking Added ******");
    }

    // View Bookings
    public void viewBookings() {
        if (count == 0) {
            System.out.println("No bookings available.");
        } else {
            for (int i = 0; i < count; i++) {
                double total = bookings[i].days * bookings[i].rentPerDay;
                System.out.println("Room No: " + bookings[i].roomNo + 
                                   ", Guest: " + bookings[i].guestName +
                                   ", Days: " + bookings[i].days +
                                   ", Rent/Day: " + bookings[i].rentPerDay +
                                   ", Total: " + total);
            }
        }
        System.out.println("****** View Bookings ******");
    }

    // Update Booking
    public void updateBooking(Scanner sc) {
        System.out.println("Enter existing Room Number to update:");
        int roomNo = sc.nextInt();
        sc.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (bookings[i].roomNo == roomNo) {
                System.out.println("Enter new Guest Name:");
                bookings[i].guestName = sc.nextLine();

                System.out.println("Enter new Number of Days:");
                bookings[i].days = sc.nextInt();

                System.out.println("Enter new Rent Per Day:");
                bookings[i].rentPerDay = sc.nextDouble();

                System.out.println("****** Booking Updated Successfully ******");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Booking with Room No " + roomNo + " not found.");
        }
    }

    // Delete Booking
    public void deleteBooking(Scanner sc) {
        System.out.println("Enter Room Number to delete booking:");
        int roomNo = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (bookings[i].roomNo == roomNo) {
                // Shift array elements
                for (int j = i; j < count - 1; j++) {
                    bookings[j] = bookings[j + 1];
                }
                bookings[count - 1] = null;
                count--;
                System.out.println("****** Booking Deleted Successfully ******");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Booking with Room No " + roomNo + " not found.");
        }
    }

    // Run Menu
    public void run() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. Add Booking");
            System.out.println("2. View Bookings");
            System.out.println("3. Update Booking");
            System.out.println("4. Delete Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBooking(sc);
                    break;
                case 2:
                    viewBookings();
                    break;
                case 3:
                    updateBooking(sc);
                    break;
                case 4:
                    deleteBooking(sc);
                    break;
                case 5:
                    System.out.println("Exit...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 5);
    }

    public static void main(String args[]) {
        HotelManagement hm = new HotelManagement();
        hm.run();
    }
}