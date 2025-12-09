package io;

import enums.Department;
import enums.Position;
import exceptions.CorruptedDataFormatException;
import exceptions.InvalidDataException;
import model.Employee;
import model.FullTimeEmployee;
import model.PartTimeEmployee;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler implements Runnable
{
    // Variables
    private final Path FILE_PATH;
    private List<Employee> employees;
    private final boolean saveMode; // true = save, false = load

    // Constructor
    public FileHandler(Path FILE_PATH, List<Employee> employees, boolean saveMode)
    {
        this.FILE_PATH = FILE_PATH;
        this.employees = employees;
        this.saveMode = saveMode;
    }

    public List<Employee> loadEmployees() throws IOException, InvalidDataException, CorruptedDataFormatException
    {
        List<Employee> loaded = new ArrayList<>();

        // If the file doesn't exist yet, just return an empty list instead of failing
        if (!Files.exists(FILE_PATH))
        {
            return loaded;
        }

        try (BufferedReader br = Files.newBufferedReader(FILE_PATH))
        {
            String line;

            while ((line = br.readLine()) != null)
            {
                try
                {
                   String[] parts = line.split(",");

                   if (parts.length < 7)
                   {
                       throw new CorruptedDataFormatException("Not enough fields: " + line);
                   }

                   String type = parts[0];
                   int id = Integer.parseInt(parts[1]);
                   String firstName = parts[2];
                   String lastName = parts[3];
                   LocalDate dob = LocalDate.parse(parts[4]);
                   Position position = Position.valueOf(parts[5]);
                   Department dept = Department.valueOf(parts[6]);

                   Employee e;

                   switch (type)
                   {
                       case "FULL_TIME":
                           double salary = Double.parseDouble(parts[7]);
                           e = new FullTimeEmployee(id, firstName, lastName, dob, position, dept, null, salary);
                           break;

                       case "PART_TIME":
                           double rate = Double.parseDouble(parts[7]);
                           double hours = Double.parseDouble(parts[8]);
                           e = new PartTimeEmployee(id, firstName, lastName, dob, position, dept, null, rate, hours);
                           break;

                       default:
                           throw new InvalidDataException("Unknown employee type: " + type);
                   }

                   loaded.add(e);
                }
                catch (Exception ex)
                {
                    // Wrap any parsing problem as a corrupted data
                    throw new CorruptedDataFormatException("Error parsing line: " + line + " => " + ex.getMessage());
                }
            }
        }

        return loaded;
    }

    public void saveEmployees() throws IOException
    {
        try (BufferedWriter bw = Files.newBufferedWriter(FILE_PATH))
        {
            for (Employee e : employees)
            {
                StringBuilder sb = new StringBuilder();

                if (e instanceof FullTimeEmployee)
                {
                    FullTimeEmployee f = (FullTimeEmployee) e;
                    sb.append("FULL_TIME").append(',');
                    sb.append(f.getId()).append(',');
                    sb.append(f.getFirstName()).append(',');
                    sb.append(f.getLastName()).append(',');
                    sb.append(f.getDateOfBirth()).append(',');
                    sb.append(f.getCurrentPosition().name()).append(',');
                    sb.append(f.getDepartment().name()).append(',');
                    sb.append(f.getSalary());
                }
                else if (e instanceof PartTimeEmployee)
                {
                    PartTimeEmployee p = (PartTimeEmployee) e;
                    sb.append("PART_TIME").append(',');
                    sb.append(p.getId()).append(',');
                    sb.append(p.getFirstName()).append(',');
                    sb.append(p.getLastName()).append(',');
                    sb.append(p.getDateOfBirth()).append(',');
                    sb.append(p.getCurrentPosition().name()).append(',');
                    sb.append(p.getDepartment().name()).append(',');
                    sb.append(p.getHourlyRate()).append(',');
                    sb.append(p.getHoursWorked());
                }

                bw.write(sb.toString());
                bw.newLine();
            }
        }
    }

    @Override
    public void run()
    {
        try
        {
            if (saveMode)
            {
                saveEmployees();
            }
            else
            {
                this.employees = loadEmployees();
            }
        }
        catch (Exception e)
        {
            System.err.println("FileHandler thread error: " + e.getMessage());
        }
    }

    public List<Employee> getEmployees()
    {
        return employees;
    }
}
