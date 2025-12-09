package model;

import enums.*;
import exceptions.*;

import java.util.*;
import java.time.LocalDate;

public class FullTimeEmployee extends Employee
{
    // Variables
    private double salary;
    private List<String> benefits = new ArrayList<>();

    // Constructor
    public FullTimeEmployee(
            int id,
            String firstName,
            String lastName,
            LocalDate dateOfBirth,
            Position currentPosition,
            Department department,
            Employee manager,
            double salary
    ) throws InvalidIdException, InvalidAgeException
    {
        super(id, firstName, lastName, dateOfBirth, currentPosition, department, manager);
        this.salary = salary;
    }

    // Getters & Setters
    public double getSalary()
    {
        return salary;
    }

    public void setSalary(double salary)
    {
        if (salary < 0)
        {
            throw new IllegalArgumentException("Salary must be non-negative.");
        }

        this.salary = salary;
    }

    public List<String> getBenefits()
    {
        return benefits;
    }

    public void setBenefits(String benefit)
    {
        benefits.add(benefit);
    }

    @Override
    public void getPaid()
    {
        System.out.printf("Full-time employee %s %s is paid a salary of %.2f%n",
                getFirstName(), getLastName(), salary);
    }
}
