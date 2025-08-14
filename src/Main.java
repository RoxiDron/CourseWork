public class Main {

    private static Employee[] employees = new Employee[10];
    private static int count = 0;

    public static void main(String[] args) {

        addEmployee(new Employee("Лукьянов З.И.", 1, 30000));
        addEmployee(new Employee("Сенькин П.П.", 2, 20000));
        addEmployee(new Employee("Кириллов Е.Д.", 3, 45000));
        addEmployee(new Employee("Кулёв К.П.", 4, 50000));
        addEmployee(new Employee("Моисеев М.П.", 5, 65000));


        System.out.println("Список всех сотрудников:");
        printAllEmployees();

        System.out.println("\nОбщая сумма зарплат: " + calculateTotalSalary() + " руб.");

        System.out.println("\nСотрудник с минимальной зарплатой:");
        System.out.println(findMinSalary());

        System.out.println("\nСотрудник с максимальной зарплатой:");
        System.out.println(findMaxSalary());

        System.out.println("\nСредняя зарплата: " + calculateAverageSalary() + " руб.");

        System.out.println("\nСписок ФИО сотрудников:");
        printFioList();
    }


    private static void addEmployee(Employee employee) {
        if (count < employees.length) {
            employees[count++] = employee;
        }
    }


    public static void printAllEmployees() {
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i]);
        }
    }


    public static double calculateTotalSalary() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += employees[i].getSalary();
        }
        return sum;
    }


    public static Employee findMinSalary() {
        if (count == 0) return null;

        Employee minEmployee = employees[0];
        for (int i = 1; i < count; i++) {
            if (employees[i].getSalary() < minEmployee.getSalary()) {
                minEmployee = employees[i];
            }
        }
        return minEmployee;
    }


    public static Employee findMaxSalary() {
        if (count == 0) return null;

        Employee maxEmployee = employees[0];
        for (int i = 1; i < count; i++) {
            if (employees[i].getSalary() > maxEmployee.getSalary()) {
                maxEmployee = employees[i];
            }
        }
        return maxEmployee;
    }


    public static double calculateAverageSalary() {
        if (count == 0) return 0;
        return calculateTotalSalary() / count;
    }


    public static void printFioList() {
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i].getFio());
        }
    }
}
