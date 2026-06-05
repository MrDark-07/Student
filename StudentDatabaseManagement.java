import java.util.*;
class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private double cgpa;
    public Student(int id, String name, int age, String course, double cgpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.cgpa = cgpa;
    }
    public int getId()       { return id; }
    public String getName()  { return name; }
    public int getAge()      { return age; }
    public String getCourse(){ return course; }
    public double getCgpa()  { return cgpa; }
    public void setName(String name)    { this.name = name; }
    public void setAge(int age)         { this.age = age; }
    public void setCourse(String course){ this.course = course; }
    public void setCgpa(double cgpa)    { this.cgpa = cgpa; }
    @Override
    public String toString() {
        return String.format("| %-5d | %-20s | %-5d | %-20s | %-6.2f |",
                id, name, age, course, cgpa);
    }
}

class StudentDatabase {
    private final List<Student> students = new ArrayList<>();
    private int nextId = 1;

    public void addStudent(String name, int age, String course, double cgpa) {
        students.add(new Student(nextId++, name, age, course, cgpa));
        System.out.println("✔  Student added successfully!");
    }
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found in the database.");
            return;
        }
        printHeader();
        students.forEach(System.out::println);
        printFooter();
    }

    public void searchById(int id) {
        students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .ifPresentOrElse(
                        s -> { printHeader(); System.out.println(s); printFooter(); },
                        () -> System.out.println("Student with ID " + id + " not found.")
                );
    }

    public void searchByName(String name) {
        List<Student> results = students.stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .toList();
        if (results.isEmpty()) {
            System.out.println("No student found with name: " + name);
        } else {
            printHeader();
            results.forEach(System.out::println);
            printFooter();
        }
    }
      public void updateStudent(int id, Scanner sc) {
        Optional<Student> opt = students.stream().filter(s -> s.getId() == id).findFirst();
        if (opt.isEmpty()) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        Student s = opt.get();
        System.out.println("Updating student: " + s.getName());
        System.out.print("New Name   (Enter to keep '" + s.getName() + "'): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("New Age    (0 to keep " + s.getAge() + "): ");
        int age = Integer.parseInt(sc.nextLine().trim());
        if (age != 0) s.setAge(age);

        System.out.print("New Course (Enter to keep '" + s.getCourse() + "'): ");
        String course = sc.nextLine().trim();
        if (!course.isEmpty()) s.setCourse(course);

        System.out.print("New CGPA   (0 to keep " + s.getCgpa() + "): ");
        double cgpa = Double.parseDouble(sc.nextLine().trim());
        if (cgpa != 0) s.setCgpa(cgpa);

        System.out.println("✔  Student updated successfully!");
    }
    public void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        System.out.println(removed
                ? "✔  Student with ID " + id + " deleted."
                : "Student with ID " + id + " not found.");
    }
    public int count() { return students.size(); }

    private void printHeader() {
        System.out.println("+-------+----------------------+-------+----------------------+--------+");
        System.out.println("| ID    | Name                 | Age   | Course               | CGPA   |");
        System.out.println("+-------+----------------------+-------+----------------------+--------+");
    }

    private void printFooter() {
        System.out.println("+-------+----------------------+-------+----------------------+--------+");
        System.out.println("Total records: " + students.size());
    }
}

public class StudentDatabaseManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDatabase db = new StudentDatabase();
        db.addStudent("Alice Johnson",  20, "Computer Science",  9.1);
        db.addStudent("Bob Kumar",      21, "Electronics",       8.4);
        db.addStudent("Clara Patel",    19, "Mechanical Eng.",   8.8);
        db.addStudent("David Rajan",    22, "Civil Engineering", 7.6);
        db.addStudent("Eva Sundaram",   20, "Computer Science",  9.4);

        System.out.println("\n========================================");
        System.out.println("  STUDENT DATABASE MANAGEMENT SYSTEM  ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.println("\n--- ADD STUDENT ---");
                    System.out.print("Name   : "); String name   = sc.nextLine();
                    System.out.print("Age    : "); int    age    = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Course : "); String course = sc.nextLine();
                    System.out.print("CGPA   : "); double cgpa   = Double.parseDouble(sc.nextLine().trim());
                    db.addStudent(name, age, course, cgpa);
                }
                case 2 -> {
                    System.out.println("\n--- ALL STUDENTS ---");
                    db.displayAll();
                }
                case 3 -> {
                    System.out.println("\n--- SEARCH BY ID ---");
                    System.out.print("Enter Student ID: ");
                    db.searchById(Integer.parseInt(sc.nextLine().trim()));
                }
                case 4 -> {
                    System.out.println("\n--- SEARCH BY NAME ---");
                    System.out.print("Enter Student Name: ");
                    db.searchByName(sc.nextLine().trim());
                }
                case 5 -> {
                    System.out.println("\n--- UPDATE STUDENT ---");
                    System.out.print("Enter Student ID to update: ");
                    db.updateStudent(Integer.parseInt(sc.nextLine().trim()), sc);
                }
                case 6 -> {
                    System.out.println("\n--- DELETE STUDENT ---");
                    System.out.print("Enter Student ID to delete: ");
                    db.deleteStudent(Integer.parseInt(sc.nextLine().trim()));
                }
                case 7 -> {
                    System.out.println("Total students in database: " + db.count());
                }
                case 8 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please select 1-8.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("""

                ----------------------------------------
                          MAIN MENU
                ----------------------------------------
                  1. Add Student
                  2. View All Students
                  3. Search by ID
                  4. Search by Name
                  5. Update Student
                  6. Delete Student
                  7. Total Student Count
                  8. Exit
                ----------------------------------------""");
    }
}