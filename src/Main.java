public class Main {
    public static void main(String[] args) {
        Employee worker1 = new Employee("Surname1", "Name1", "Patronymic1", (short) 1, 50);
        Employee worker2 = new Employee("Surname2", "Name2", "Patronymic2", (short) 2, 75);
        Employee worker3 = new Employee("Surname3", "Name3", "Patronymic3", (short) 3, 100);
        Employee worker4 = new Employee("Surname4", "Name4", "Patronymic4", (short) 4, 125);
        Employee worker5 = new Employee("Surname5", "Name5", "Patronymic5", (short) 5, 150);
        Employee worker6 = new Employee("Surname6", "Name6", "Patronymic6", (short) 1, 175);
        Employee worker7 = new Employee("Surname7", "Name7", "Patronymic7", (short) 2, 200);
        Employee worker8 = new Employee("Surname8", "Name8", "Patronymic8", (short) 3, 225);
        Employee worker9 = new Employee("Surname9", "Name9", "Patronymic9", (short) 4, 250);
        Employee worker10 = new Employee("Surname10", "Name10", "Patronymic10", (short) 5, 275);
        Employee worker11 = new Employee("Surname11", "Name11", "Patronymic11", (short) 1, 300);


        EmployeeBook book = new EmployeeBook();

        book.addEmployee(worker1);
        book.addEmployee(worker2);
        book.addEmployeeByCheck(worker3);
        book.addEmployeeByCheck(worker4);
        book.addEmployeeByCheck(worker5);
        book.addEmployeeByCheck(worker6);
        book.addEmployeeByCheck(worker7);
        book.addEmployeeByCheck(worker8);
        book.addEmployeeByCheck(worker9);
        book.addEmployeeByCheck(worker10);
        book.addEmployeeByCheck(worker11);

        book.printInfo();
        System.out.print(book.getAverageSalary());
        System.out.print(book.getTaxes("PROPORTIONAL"));
        System.out.print(book.getTaxes("PROGRESSIVE"));
        book.indexate((short) 1, 0.15);
        book.showEmployeeBySalary((short) 1, 100);
        book.kakayatoDich(200, (short) 3);
        book.isExist(worker1);
        book.isExist(worker11);
        book.getEmployeeById(5);

    }
}