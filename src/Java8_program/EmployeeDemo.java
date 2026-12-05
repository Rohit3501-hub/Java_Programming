
import java.util.ArrayList;
import java.util.List;

@FunctionalInterface
interface EmpSalary {
    void displaySalary();
}

class Employee implements EmpSalary {

    int id;
    double salary;
    String name;

    public Employee(int id, double salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void displaySalary() {
        System.out.println(
                "ID: " + id +
                        " Salary: " + salary +
                        " Name: " + name
        );
    }
}

public class EmployeeDemo {

    public static void main(String[] args) {

        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(101, 15000, "Rohit"));
        employeeList.add(new Employee(102, 18000, "Sujay"));
        employeeList.add(new Employee(103, 17000, "Arun"));
        employeeList.add(new Employee(104, 12000, "Ajay"));

        employeeList.stream()
                .filter(employee -> employee.getSalary() > 15000)
                .forEach(Employee::displaySalary);
    }
}
