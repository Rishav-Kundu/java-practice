package OOPs.employeesalary;


public class EmployeeMain {
    public static void main(String[] args) {
        Employee e = new Employee(1, "Rishav", 20000);

        e.display();

        e.raiseSalary(10);

        System.out.println("After increment:");
        e.display();
    }
}
