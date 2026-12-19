public class Main {
    public static void main(String[] args) {
        Flight f1 = new Flight("KC101", "Astana", "Almaty", "2026-12-25 08:30", 25000, 150, 150);
        Flight f2 = new Flight("KC202", "Astana", "Shymkent", "2026-12-26 14:00", 32000, 120, 120);
        Flight f3 = new Flight("KC101", "Astana", "Almaty", "2026-12-25 08:30", 25000, 150, 150);

        Passenger p1 = new Passenger(1, "Aruzhan Sadykova", "N1234567", "aruzhan@mail.kz", 21);
        Passenger p2 = new Passenger(2, "Dias Nurlanov", "N7654321", "dias@mail.kz", 8);

        Booking b1 = new Booking(101, f1, p1, "12A", "NEW");
        Booking b2 = new Booking(102, f2, p2, "7C", "NEW");

        b1.confirm();
        f2.setPrice(30000);

        System.out.println("=== Flights ===");
        System.out.println(f1);
        System.out.println(f2);

        System.out.println("=== Passengers ===");
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("=== Bookings ===");
        System.out.println(b1);
        System.out.println(b2);

        System.out.println("Total price for booking 101: " + b1.getTotalPrice());
        System.out.println("Total price for booking 102 (child): " + b2.getTotalPrice());

        System.out.println("=== Compare objects ===");
        System.out.println("f1 == f3: " + (f1 == f3));
        System.out.println("f1.equals(f3): " + f1.equals(f3));
        System.out.println("f1.equals(f2): " + f1.equals(f2));

        b2.cancel();
        System.out.println("Booking 102 status: " + b2.getStatus());
    }
}