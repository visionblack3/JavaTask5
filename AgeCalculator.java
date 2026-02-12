import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter birthday (YYYY-MM-DD): ");
        String input = sc.nextLine();

        try {
            // 1. Parsing the string input to a LocalDate object
            LocalDate birthday = LocalDate.parse(input);
            LocalDate today = LocalDate.now();

            // 2. Calculating the Period between the two dates
            Period age = Period.between(birthday, today);

            // 3. Outputting the result in the requested format
            System.out.printf("Age: %d years, %d months, %d days%n", 
                              age.getYears(), age.getMonths(), age.getDays());
            
        } catch (Exception e) {
            System.out.println("Invalid format");
        } finally {
            sc.close();
        }
    }
}
