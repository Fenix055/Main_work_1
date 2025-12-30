
public class EmployeeBook {
    private static Employee[] book = new Employee[10];
    private static short count;

    public EmployeeBook() {

    }

    public void addEmployee(Employee employee) {
        if (count < 10) {
            book[count] = employee;
            count++;
        } else {
            System.out.println("Ошибка ввода, книга заполнена.");
        }
    }

    public void printInfo() {
        for (Employee employee : book) {
            System.out.print(employee.toString());
        }
    }

    public int getAverageSalary() {
        int sum = 0;
        short count = 0;
        for (; count < 10; count++) {
            sum += book[count].getSalary();
        }
        return sum / count;
    }

    public double getTaxes(String type) {
        double taxes = 0;
        switch (type) {
            case "PROPORTIONAL":
                taxes = getAverageSalary() * count * 0.13;
                break;
            case "PROGRESSIVE":
                for (short i = 0; i < count; i++) {
                    int salary = book[i].getSalary();
                    if (salary < 150) {
                        taxes += salary * 0.13;
                    } else if (salary < 350) {
                        taxes += salary * 0.17;
                    } else {
                        taxes += salary * 0.21;
                    }
                }
                break;
            default:
                System.out.println("Неверный тип налога.");
        }
        return taxes;
    }

    public void indexate(short department, double percent) {
        for (Employee employee : book) {
            if (employee.getDepartment() != department) {
                continue;
            } else {
                employee.setSalary((int) (employee.getSalary() * (1 + percent)));
            }
        }
    }

    public void showEmployeeBySalary(short department, int salary) {
        if (department > 5 || department < 1) {
            System.out.print("Неверный номер отдела.");
        } else {
            for (short i = 0; i < count; i++) {
                if (book[i].getDepartment() == department || book[i].getSalary() >= salary) {
                    System.out.print(i + " ");
                    book[i].printShortInfo();
                    break;
                }
            }
        }
    }

    public void kakayatoDich(int wage, short employeeNumber) {
        short count = 0;
        while (book[count] != null) {
            if (book[count].getSalary() < wage) {
                book[count].printInfo();
                employeeNumber--;
                if (employeeNumber == 0) break;
            }
            count++;
        }
    }

    public boolean isExist(Employee employee1) {
        boolean exist = false;
        for (Employee employee2 : book) {
            if (employee2.equals(employee1)) {
                exist = true;
                break;
            }
        }
        return exist;
    }

    public void addEmployeeByCheck(Employee employee) {
        boolean added = false;
        for (short i = 0; i < 10; i++) {
            if (book[i] == null) {
                book[i] = employee;
                count++;
                added = true;
                break;
            }
        }
        if (!added) System.out.println("Место не найдено.");
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : book) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}
