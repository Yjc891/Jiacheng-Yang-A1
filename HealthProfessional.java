
public class HealthProfessional {
    // 1. Required instance variables
    private int id; // ID (numbers only)
    private String name;
    // 2. Another relevant variable. Let's choose 'department'
    private String department;

    // 3. Default constructor
    public HealthProfessional() {
        this.id = 0;
        this.name = "Unknown";
        this.department = "General";
    }

    // 4. Second constructor that initialises all the instance variables.
    public HealthProfessional(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // 5. A method that prints all instance variables.
    public void printDetails() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Department: " + this.department);
    }

    // Getter methods (will be useful later)
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
}