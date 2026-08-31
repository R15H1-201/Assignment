//FIND THE BUG

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        name = name;
        marks = marks;
    }
}

public class Q5 {
    public static void main(String[] args) {
        Student s = new Student("Riya", 88);
        System.out.println(s.name + " " + s.marks);
    }
}

// a) What does this actually print?
// b) Explain what the assignment name = name; is really doing.
// c) Fix it by changing two characters per line. What are they, and what do they mean?