package model;

import enums.Department;
import enums.Position;
import exceptions.InvalidAgeException;
import exceptions.InvalidIdException;

import java.time.LocalDate;

public class PayrollEmployee extends FullTimeEmployee
{
    // Constructor
    public PayrollEmployee(int id,
                           String firstName,
                           String lastName,
                           LocalDate dateOfBirth,
                           Position currentPosition,
                           Department department,
                           Employee manager,
                           double salary)
            throws InvalidIdException, InvalidAgeException
    {
        super(id, firstName, lastName, dateOfBirth, Position.ACCOUNTANT, Department.PAYROLL, manager, salary);
    }

    @Override
    public void getPaid()
    {
        System.out.printf("Payroll employee %s %s processes their own salary of %.2f%n",
                getFirstName(), getLastName(), getSalary());
    }
}
