package model;

import enums.Department;
import enums.Position;
import exceptions.InvalidAgeException;
import exceptions.InvalidIdException;

import java.time.LocalDate;

public class PartTimeEmployee extends Employee
{
    // Variables
    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public PartTimeEmployee(int id,
                            String firstName,
                            String lastName,
                            LocalDate dateOfBirth,
                            Position currentPosition,
                            Department department,
                            Employee manager,
                            double hourlyRate,
                            double hoursWorked)
            throws InvalidIdException, InvalidAgeException
    {
        super(id, firstName, lastName, dateOfBirth, currentPosition, department, manager);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Getters & setters
    public double getHourlyRate()
    {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate)
    {
        if (hourlyRate < 0)
        {
            throw new IllegalArgumentException("Hourly rate must be non-negative.");
        }

        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked()
    {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked)
    {
        if (hoursWorked < 0)
        {
            throw new IllegalArgumentException("Hours worked must be non-negative.");
        }

        this.hoursWorked = hoursWorked;
    }

    @Override
    public void getPaid()
    {
        double amount = hourlyRate * hoursWorked;
        System.out.printf("Part-time employee %s %s is paid %.2f (%.2f x %.2f hours)%n",
                getFirstName(), getLastName(), amount, hourlyRate, hoursWorked);
    }
}
