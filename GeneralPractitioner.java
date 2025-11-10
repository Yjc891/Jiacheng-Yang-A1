// Part 2: Child Class 1 - General Practitioner
public class GeneralPractitioner extends HealthProfessional {
    // 1. Add unique instance variables to distinguish from other health professionals
    // General practitioners may have the attribute of 'whether they provide home visits'.
    private boolean doesHomeVisits;
    
    // 2. Add another unique attribute: maximum daily number of patients
    private int maxPatientsPerDay;

    // 3. Default constructor
    public GeneralPractitioner() {
        super(); // Call the default constructor of the parent class
        this.doesHomeVisits = false;
        this.maxPatientsPerDay = 20; // Default value
    }

    // 4. The second constructor - initializes all variables (including inherited ones)
    public GeneralPractitioner(int id, String name, String department, 
                              boolean doesHomeVisits, int maxPatientsPerDay) {
        // Call the constructor of the parent class to initialize inherited properties
        super(id, name, department); 
        // Initialize the subclass's own properties
        this.doesHomeVisits = doesHomeVisits;
        this.maxPatientsPerDay = maxPatientsPerDay;
    }

    // 5. Override the method for printing details - demonstrating polymorphism
    @Override
    public void printDetails() {
        System.out.println("=== General Practitioner Details ===");
        super.printDetails(); // First call the parent class's print method
        System.out.println("Provide door-to-door service: " + (this.doesHomeVisits ? "yes" : "no"));
        System.out.println("Maximum daily patient intake: " + this.maxPatientsPerDay + " patient");
        System.out.println(); // Blank lines make the output clearer.
    }

    // 6. Methods unique to the subclass
    public void conductHealthCheck() {
        System.out.println(this.getName() + " Undergoing a routine health check...");
    }
    
    // 7. Getter and Setter method
    public boolean isDoesHomeVisits() {
        return doesHomeVisits;
    }
    
    public void setDoesHomeVisits(boolean doesHomeVisits) {
        this.doesHomeVisits = doesHomeVisits;
    }
    
    public int getMaxPatientsPerDay() {
        return maxPatientsPerDay;
    }
    
    public void setMaxPatientsPerDay(int maxPatientsPerDay) {
        this.maxPatientsPerDay = maxPatientsPerDay;
    }
}