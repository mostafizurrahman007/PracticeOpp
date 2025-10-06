import java.time.LocalDate;

public class DatabaseSimulator {

    // Simulates a database failure
    public void readDatabase() throws Exception {
        throw new Exception("Simulated database connection failure");
    }

    // Prints user information (non-static)
    public void printUserInfo(String name, String phone, int age, LocalDate dob, boolean isActive) {
        System.out.println("User Info:");
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Age: " + age);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Active: " + isActive);
    }

    // Converts USD to local currency using a fixed exchange rate
    public void conversion() {
        double usd = 100.0;
        double converted = convertDollarsToMyLocalCurrency(usd);
        System.out.println(usd + " USD is approximately " + converted + " in local currency (example rate)");
    }

    // Actual conversion logic
    private double convertDollarsToMyLocalCurrency(double usd) {
        double exchangeRate = 115.0; // Example exchange rate
        return usd * exchangeRate;
    }

    // Returns a day name based on a number
    public static String getDayName(int number) {
        switch (number) {
            case 1:
                return "Monday";
            case 2:
                return "Tuesday";
            default:
                return "I don't know this day name yet";
        }
    }

    // Main method: entry point of the program
    public static void main(String[] args) {
        DatabaseSimulator simulator = new DatabaseSimulator();

        try {
            simulator.readDatabase();
        } catch (Exception e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }

        // Call instance method
        simulator.printUserInfo("John Doe", "+880123456789", 30, LocalDate.of(1995, 10, 20), true);
        // Call conversion
        simulator.conversion();

        // Test getDayName
        System.out.println("Day 1 is: " + getDayName(1));
        System.out.println("Day 2 is: " + getDayName(2));
        System.out.println("Day 5 is: " + getDayName(5));
    }
}
