public class Main {
    public static void main(String[] args) {

        Room room1 = new Room(101, "Standard", 15000);
        Room room2 = new Room(202, "Deluxe", 25000);

        Guest guest1 = new Guest("Ali", "77011111111");
        Guest guest2 = new Guest("Dias" +
                "", "77022222222");

        Booking booking1 = new Booking(1, guest1, room1, 3);
        Booking booking2 = new Booking(2, guest2, room2, 2);

        System.out.println("===== BOOKING 1 =====");
        booking1.printInfo();

        System.out.println();

        System.out.println("===== BOOKING 2 =====");
        booking2.printInfo();

        System.out.println();
        System.out.println("===== ROOM PRICE COMPARISON =====");

        if (room1.getPricePerNight() < room2.getPricePerNight()) {
            System.out.println("Room " + room1.getRoomNumber()
                    + " is cheaper per night.");
        } else if (room1.getPricePerNight() > room2.getPricePerNight()) {
            System.out.println("Room " + room2.getRoomNumber()
                    + " is cheaper per night.");
        } else {
            System.out.println("The rooms have the same price per night.");
        }

        System.out.println();
        System.out.println("===== TOTAL PRICE COMPARISON =====");

        if (booking1.calculateTotalPrice() > booking2.calculateTotalPrice()) {
            System.out.println("Booking 1 is more expensive.");
        } else if (booking1.calculateTotalPrice() < booking2.calculateTotalPrice()) {
            System.out.println("Booking 2 is more expensive.");
        } else {
            System.out.println("Both bookings have the same total price.");
        }

        System.out.println();
        System.out.println("===== UPDATE BOOKING =====");

        booking1.setNights(4);

        System.out.println("Updated nights: " + booking1.getNights());
        System.out.println("Updated total price: "
                + booking1.calculateTotalPrice() + " KZT");

        System.out.println();
        System.out.println("Total bookings created: "
                + Booking.getBookingCount());
    }
}

class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerNight;

    public Room(int roomNumber, String roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public void printInfo() {
        System.out.println("Room number: " + roomNumber);
        System.out.println("Room type: " + roomType);
        System.out.println("Price per night: " + pricePerNight + " KZT");
    }
}

class Guest {
    private String name;
    private String phoneNumber;

    public Guest(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void printInfo() {
        System.out.println("Guest name: " + name);
        System.out.println("Phone number: " + phoneNumber);
    }
}

class Booking {
    private int bookingId;
    private Guest guest;
    private Room room;
    private int nights;
    private static int bookingCount = 0;

    public Booking(int bookingId, Guest guest, Room room, int nights) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        bookingCount++;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public int getNights() {
        return nights;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public double calculateTotalPrice() {
        return room.getPricePerNight() * nights;
    }

    public void printInfo() {
        System.out.println("Booking ID: " + bookingId);
        guest.printInfo();
        room.printInfo();
        System.out.println("Number of nights: " + nights);
        System.out.println("Total price: " + calculateTotalPrice() + " KZT");
    }

    public static int getBookingCount() {
        return bookingCount;
    }
}