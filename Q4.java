// FIND THE BUG

class Account {
    private long balance;
    void Account(long opening) {
        balance = opening;
    }
    long balance() {
         return balance; 
    }
}
public class Q4 {
    public static void main(String[] args) {
        Account acc = new Account(5000);
System.out.println(acc.balance());
}
}

// The compiler says:
// error: constructor Account in class Account cannot be applied to given types;
//  Account acc = new Account(5000);
//  ^
//  required: no arguments
//  found: int
// a) Which single word makes this fail, and why does removing it fix everything?
// b) The error says “required: no arguments”. Where did that zero-argument constructor come from, given
// that nobody wrote one?