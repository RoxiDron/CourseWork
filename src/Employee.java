import java.util.Objects;
class Employee {

    private static int idCounter = 1;


    private final int id;
    private String fio;
    private int department;
    private double salary;


    public Employee(String fio, int department, double salary) {
        this.id = idCounter++;
        this.fio = fio;
        this.department = department;
        this.salary = salary;
    }


    public int getId() {
        return id;
    }

    public String getFio() {
        return fio;
    }

    public int getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }


    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Сотрудник №" + id +
                ", ФИО: " + fio +
                ", Отдел: " + department +
                ", Зарплата: " + salary + " руб.";
    }
}