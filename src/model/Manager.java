package model;

import enums.Department;
import enums.Position;
import exceptions.InvalidAgeException;
import exceptions.InvalidIdException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Manager extends FullTimeEmployee
{
    private List<Employee> directReports = new ArrayList<>();

    public Manager(int id,
                   String firstName,
                   String lastName,
                   LocalDate dateOfBirth,
                   Position currentPosition,
                   Department department,
                   //Employee manager,
                   double salary)
            throws InvalidIdException, InvalidAgeException
    {
        // Assume manager has no manager in this scenario
        super(id, firstName, lastName, dateOfBirth, currentPosition, department, null, salary);
    }

    public List<Employee> getDirectReports()
    {
        return directReports;
    }

    public void addDirectReport(Employee employee)
    {
        directReports.add(employee);
        employee.setManager(this);
    }

    @Override
    public void reportToManager()
    {
        System.out.printf("Manager %s %s reports directly to the President / Board.%n",
                getFirstName(), getLastName());
    }

    @Override
    public void getPaid()
    {
        System.out.printf("Manager %s %s is paid a managerial salary of %.2f%n",
                getFirstName(), getLastName(), getSalary());
    }
}
