package model;

import enums.Department;
import enums.Position;
import exceptions.InvalidAgeException;
import exceptions.InvalidIdException;

import java.time.LocalDate;

public class PartTimeInstructor extends PartTimeEmployee
{
    // Constructor
    public PartTimeInstructor(int id,
                              String firstName,
                              String lastName,
                              LocalDate dateOfBirth,
                              Employee manager,
                              double hourlyRate,
                              double hoursWorked)
            throws InvalidIdException, InvalidAgeException
    {
        super(id, firstName, lastName, dateOfBirth, Position.ADJUNCT_INSTRUCTOR, Department.STAFF,
                manager, hourlyRate, hoursWorked);
    }

    @Override
    public void getPaid()
    {
        // Reuse parent logic
        super.getPaid();
    }
}
