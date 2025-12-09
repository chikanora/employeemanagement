📌 Features

Employee Types - The system supports multiple types of employees:
- Manager
- Full-time Instructor
- Part-time Instructor
- Payroll Employee
- General Full-time and Part-time Employees

Each employee contains the following fields:
- First and Last Name
- Date of Birth
- Unique ID
- Department
- Position
- Assigned Manager

🧠 Object-Oriented Programming Concepts Demonstrated

✔ Inheritance
- Employee is an abstract superclass
- FullTimeEmployee and PartTimeEmployee extend Employee
- Specialized roles extend subtypes (e.g, FullTimeInstructor, PayrollEmployee, etc)

✔ Encapsulation
- All instance fields are private
- Getter/setter methods enforce validation

✔ Abstraction
- Employee is an abstract class defining behaviour shared across all employees

✔ Polymorphism/Dynamic Binding
- getPaid() is overridden in each subclass
- reportToManager() provides dynamic behaviour based on employee role

✔ Static Binding
- Overloaded method: getPaid(double bonus) is resolved at compile time

⚠ Custom Exception Types
The system defines multiple domain-specific exceptions:
- InvalidIdException
- InvalidAgeException
- InvalidDataException
- CorruptedDataFormatException

These exceptions validate:
✔ Employee ID
✔ Age range (18–75)
✔ Data integrity when loading files

💾 File Persistence & Multithreading

A dedicated class FileHandler implements Runnable and performs:

Saving employee data:
- FULL_TIME,id,fName,lName,dob,position,department,salary
- PART_TIME,id,fName,lName,dob,position,department,hourlyRate,hoursWorked

Loading employee data:
- Reads line-by-line
- Splits CSV values
- Reconstructs correct employee subtype

The main program runs file operations using separate threads and uses Thread.join() avoid race conditions.

▶ Sample Execution Output

Full-time employee Bob Johnson is paid a salary of 80000.00
Bob Johnson is reporting to manager Alice Smith
Employee{id=2, name='Bob Johnson', ...}

Part-time employee Carol Lee is paid 1200.00 (60.00 x 20 hours)
Carol Lee is reporting to manager Alice Smith
Employee{id=3, name='Carol Lee', ...}

Manager Alice Smith is paid a managerial salary of 120000.00
Manager Alice Smith reports directly to the President/Board.
Employee{id=1, name'Alice Smith', ...}

🚀 How to Run

1. Open project in IntelliJ, VS Code, NetBeans, etc
2. Ensure employees.csv is writable (or will be created)
3. Run the main class

On first run:
- FileHandler saves employees
- File is created
- Program loads employees back asynchronously