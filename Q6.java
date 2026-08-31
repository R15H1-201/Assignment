// PREDICT THE OUTPUT
class Ticket {
    static int issued = 0; // note the keyword
    int id;

    Ticket() {
        issued++;
        id = issued;
    }
}

public class Q6 {
    public static void main(String[] args) {
        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        Ticket t3 = new Ticket();

        System.out.println(t1.id + " " + t2.id + " " + t3.id);
        System.out.println(Ticket.issued);
        System.out.println(t1.issued);
    }
}

// a) Write the three lines this prints.
// b) How many copies of issued exist in memory? How many copies of id?
// c) Line 3 compiles, but your IDE will warn you about it. Why is Ticket.issued the correct way to write it?
