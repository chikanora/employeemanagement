import enums.Department;
import enums.Position;
import exceptions.InvalidAgeException;
import exceptions.InvalidIdException;
import io.FileHandler;
import model.Employee;
import model.FullTimeInstructor;
import model.Manager;
import model.PartTimeInstructor;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        try
        {
            List<Employee> employees = new ArrayList<>();

            // Create a manager
            // Reason why Alice position is President is because assuming Manager role is null in this scenario
            Manager manager = new Manager(1,
                    "Alice",
                    "Smith",
                    LocalDate.of(1980, 5, 15),
                    Position.PRESIDENT,
                    Department.ADMINISTRATION,
                    120000);

            // Full-time instructor
            FullTimeInstructor fullTimeInstructor = new FullTimeInstructor(2,
                    "Bob",
                    "Johnson",
                    LocalDate.of(1985, 3, 10),
                    manager,
                    80000);
            manager.addDirectReport(fullTimeInstructor);

            // Part-time instructor
            PartTimeInstructor partTimeInstructor = new PartTimeInstructor(
                    3,
                    "Carol",
                    "Lee",
                    LocalDate.of(1990, 7, 20),
                    manager,
                    60.0,
                    20
            );
            manager.addDirectReport(partTimeInstructor);

            employees.add(manager);
            employees.add(fullTimeInstructor);
            employees.add(partTimeInstructor);

            // Dynamic binding
            for (Employee e : employees)
            {
                e.getPaid();
                e.reportToManager();
                System.out.println(e);
                System.out.println();
            }

            // Static binding
            // The compiler chooses this overloaded method at compile time
            employees.get(1).getPaid(500.0);

            // Multithreading with Runnable
            Path filePath = Paths.get("employees.csv");

            // Save in a background thread
            FileHandler saveTask = new FileHandler(filePath, employees, true);
            Thread saveThread = new Thread(saveTask);
            saveThread.start();

            // Load in another background thread
            FileHandler loadTask = new FileHandler(filePath, employees, false);
            Thread loadThread = new Thread(loadTask);
            loadThread.start();
        }
        catch (InvalidIdException | InvalidAgeException e)
        {
            System.err.println("Validation error: " + e.getMessage());
        }
        catch (Exception e)
        {
            System.err.println("Unexpected error in main: " + e.getMessage());
        }
    }
}