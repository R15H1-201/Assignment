// FIND THE BUG

public class Q7 {
    int counter = 0;
    public static void main(String[] args) {
        counter++;
        System.out.println(counter);
    }
}

// The compiler says:
// error: non-static variable counter cannot be referenced from a static context
// a) Explain the error in your own words. Which object was counter supposed to belong to?
// b) Fix it in two different ways, and write both. Then say in one line when you would choose each.
// c) Connected question, and it is asked in interviews: why is main itself declared static?