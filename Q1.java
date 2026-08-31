//PREDICT THE OUTPUT

class Player{
    String name;
    int score;
    boolean active;
}
public class Q1 {
    public static void main(String[] args) {
            Player p = new Player();
            System.out.println(p.name);
            System.out.println(p.score);
            System.out.println(p.active);
    }
}

// a) Write the three lines this prints.
// b) In one sentence: how many objects exist in memory after the line class Player { ... } is
// compiled, but before main runs?