import java.util.Objects;

public class Employee {
    private static int count;
    private String surname;
    private String name;
    private String patronymic;
    private short department;
    private int salary;
    private int id;

    public Employee(String surname, String name, String patronymic, short department, int salary) {
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.department = department;
        this.salary = salary;
        this.id = count;
        count++;
    }

    public String getSurname() {
        return this.surname;
    }
    public String getName() { return this.name; }
    public String getPatronymic() { return this.patronymic; }
    public short getDepartment() { return this.department; }
    public int getSalary() { return this.salary; }
    public int getId() { return this.id; }

    public void setSurname(String surname) {
        this.surname = surname;
    }
    public void setName(String name) { this.name = name; }
    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
    public void setDepartment(short department) { this.department = department; }
    public void setSalary(int salary) { this.salary = salary; }
    public void setId(int id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", patronymic='" + patronymic + '\'' +
                ", department=" + department +
                ", salary=" + salary +
                ", id=" + id +
                '}';
    }

    public void printInfo() {
        System.out.println(toString());
    }

    public void printShortInfo() {
        System.out.println("Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary + '}');
    }

}
