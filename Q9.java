// PREDICT THE OUTPUT

class Player {
    String name;
    int score;
}

public class Q9 {

    static void giveBonus(Player p) {
        p.score += 10;
    }

    static void reset(Player p) {
        p = new Player();
        p.score = 0;
    }

    public static void main(String[] args) {
        Player hero = new Player();
        hero.name = "Karan";
        hero.score = 50;

        giveBonus(hero);
        System.out.println(hero.score);

        reset(hero);
        System.out.println(hero.score);
    }
}

// a) Write the two lines this prints.
// b) Both methods received the same variable. Why did one of them change hero and the other one did not?
// c) Rewrite reset so that it does reset the caller's player.