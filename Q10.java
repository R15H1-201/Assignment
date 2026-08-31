// BUILD IT

// Everything from today, in one class
// Build a class Employee that uses every single concept from this worksheet.
// a) A static final company name, shared by every employee.
// b) A static headcount that goes up by one every time an employee is created.
// c) Instance fields: empId, name, salaryPaise.
// d) A constructor that uses this, and assigns empId automatically from the headcount — the caller must
// never pass an ID in.
// e) void raise(double percent) — increases this employee's salary.
// f) String card() — no parameters — returns E1 | Riya | Rs 55000 | Code-Verse Labs.
// g) static int headcount().
// In main: create Riya on Rs 50,000 and Karan on Rs 40,000, give Riya a 10% raise, print both cards, then
// print the headcount. Your output must match this exactly:
// E1 | Riya | Rs 55000 | Code-Verse Labs
// E2 | Karan | Rs 40000 | Code-Verse Labs
// Headcount: 2
// h) Then answer this in writing: two employees exist. How many copies of the company name are in
// memory? How many copies of salaryPaise? Explain why

class Employee {
    static final String COMPANY_NAME = "Code-Verse Labs";
    static int count = 0;

    int empId;
    String name;
    long salaryPaise;

    Employee(String name, long salaryPaise) {
        this.name = name;
        this.salaryPaise = salaryPaise;
        count++;
        this.empId = count;
    }

    void raise(double percent) {
        this.salaryPaise += (long) (this.salaryPaise * percent / 100);
    }

    String card() {
        return "E" + this.empId + " | " + this.name + " | Rs "
                + (this.salaryPaise / 100) + " | " + COMPANY_NAME;
    }

    static int headcount() {
        return count;
    }
}

public class Q10 {
    public static void main(String[] args) {
        Employee riya = new Employee("Riya", 5000000);
        Employee karan = new Employee("Karan", 4000000);

        riya.raise(10);

        System.out.println(riya.card());
        System.out.println(karan.card());
        System.out.println("Headcount: " + Employee.headcount());
    }
}
