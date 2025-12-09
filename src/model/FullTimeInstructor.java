package model;

import enums.Department;
import enums.Position;
import exceptions.InvalidAgeException;
import exceptions.InvalidIdException;

import java.time.LocalDate;

public class FullTimeInstructor extends FullTimeEmployee
{
    // Constructor
    public FullTimeInstructor(int id,
                              String firstName,
                              String lastName,
                              LocalDate dateOfBirth,
                              Employee manager,
                              double salary)
            throws InvalidIdException, InvalidAgeException
    {
        super(id, firstName, lastName, dateOfBirth, Position.SENIOR_INSTRUCTOR, Department.STAFF, manager, salary);
    }

    @Override
    public void getPaid()
    {
        System.out.printf("Full-time instructor %s %s is paid salary %.2f%n",
                getFirstName(), getLastName(), getSalary());
    }
}
