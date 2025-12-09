package model;

import enums.*;
import exceptions.*;

import java.time.LocalDate;
import java.time.Period;

public abstract class Employee
{
    // Variables
    private int id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Position currentPosition;
    private Department department;
    private Employee manager;

    // Constructor validates id and age
    public Employee(int id,
                       String firstName,
                       String lastName,
                       LocalDate dateOfBirth,
                       Position currentPosition,
                       Department department,
                       Employee manager) throws InvalidIdException, InvalidAgeException
    {
        setId(id);
        setDateOfBirth(dateOfBirth);

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.currentPosition = currentPosition;
        this.department = department;
        this.manager = manager;
    }

    // Getters & Setters (encapsulation)
    public int getId()
    {
        return id;
    }

    public void setId(int id) throws InvalidIdException
    {
        if (id <= 0)
        {
            throw new InvalidIdException("ID must be positive.");
        }

        this.id = id;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth()
    {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) throws InvalidAgeException
    {
        int age = Period.between(dateOfBirth, LocalDate.now()).getYears();

        if (age < 18 || age > 75)
        {
            throw new InvalidAgeException("Employee age must be between 18 and 75.");
        }

        this.dateOfBirth = dateOfBirth;
    }

    public Position getCurrentPosition()
    {
        return currentPosition;
    }

    public void setCurrentPosition(Position currentPosition)
    {
        this.currentPosition = currentPosition;
    }

    public Department getDepartment()
    {
        return department;
    }

    public void setDepartment(Department department)
    {
        this.department = department;
    }

    public Employee getManager()
    {
        return manager;
    }

    public void setManager(Employee manager)
    {
        this.manager = manager;
    }

    // Polymorphism/Binding
    public abstract void getPaid();

    // Static binding: overloaded version (compile-time binding)
    public void getPaid(double bonus)
    {
        System.out.printf("%s %s received a bonus of %.2f%n", firstName, lastName, bonus);
    }

    // Dynamic binding: subclasses may override reporting behavior if needed
    public void reportToManager()
    {
        if (manager != null)
        {
            System.out.printf("%s %s is reporting to manager %s %s%n", firstName, lastName,
                    manager.getFirstName(), manager.getLastName());
        }
        else
        {
            System.out.printf("%s %s has no manager assigned.%n", firstName, lastName);
        }
    }

    @Override
    public String toString()
    {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", currentPosition=" + currentPosition +
                ", department=" + department +
                ", manager=" + manager +
                '}';
    }
}
