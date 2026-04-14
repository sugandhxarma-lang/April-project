public class Student {
    // Private fields
    private String name;
    private int[] marks;

    // Constructor
    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    // Method to calculate average
    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Method to assign grade
    public String assignGrade() {
        double avg = calculateAverage();

        if (avg >= 90) {
            return "A+";
        } else if (avg >= 75) {
            return "A";
        } else if (avg >= 60) {
            return "B";
        } else if (avg >= 50) {
            return "C";
        } else {
            return "F";
        }
    }

    // Display details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + assignGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        // Test data
        int[] marks = {85, 90, 78, 88, 92};

        // Create object
        Student s1 = new Student("Rahul", marks);

        // Display result
        s1.display();
    }
} {
    
}
