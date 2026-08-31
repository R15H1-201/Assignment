// PREDICT THE OUTPUT
// a) Write the three lines this prints.
// b) Explain, in one sentence, why line 1 prints what it prints even though you never touched p1 after
// creating it.
// c) p1 and p3 hold identical data. Why is p1 == p3 still false?

class Player{
    String name;
    int score;
}
public class Q3 {
    public static void main(String[] args) {
        Player p1 = new Player();
        p1.name = "Riya";
        p1.score = 50;
        Player p2 = p1; // look at this line very carefully
        p2.score = 90;
        Player p3 = new Player();
        p3.name = "Riya";
        p3.score = 90;
        System.out.println(p1.score);
        System.out.println(p1 == p2);
        System.out.println(p1 == p3);
    }
}
