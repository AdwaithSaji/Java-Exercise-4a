import java.util.ArrayList;
//URK23CS1274
class Employee {
    int empId;
    String empName;
    String email;
    String gender;
    float salary;
    public Employee(int empId, String empName, String email, String gender, float salary) {
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.gender = gender;
        this.salary = salary;
    }
    public void GetEmployeeDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name       : " + empName);
        System.out.println("Email      : " + email);
        System.out.println("Gender     : " + gender);
        System.out.println("Salary     : $" + salary);
        System.out.println("---------------------------------");
    }
}
class EmployeeDB {
    ArrayList<Employee> list = new ArrayList<>();

    public boolean addEmployee(Employee e) {
        return list.add(e);
    }
    public boolean deleteEmployee(int empId) {
        for (Employee e : list) {
            if (e.empId == empId) {
                return list.remove(e);
            }
        }
        return false;
    }
    public String showPaySlip(int empId) {
        for (Employee e : list) {
            if (e.empId == empId) {
                return "========== PAYSLIP ==========\n" +
                       "Employee ID: " + e.empId + "\n" +
                       "Name       : " + e.empName + "\n" +
                       "Net Salary : $" + e.salary + "\n" +
                       "=============================\n";
            }
        }
        return "Employee with ID " + empId + " not found in the database.\n";
    }
}

public class Main {
    public static void main(String[] args) {
        EmployeeDB db = new EmployeeDB();

        Employee emp1 = new Employee(101, "Alice Smith", "alice.smith@example.com", "Female", 65000.0f);
        Employee emp2 = new Employee(102, "Bob Jones", "bob.jones@example.com", "Male", 72000.0f);
        Employee emp3 = new Employee(103, "Charlie Brown", "charlie.b@example.com", "Male", 58000.0f);

        db.addEmployee(emp1);
        db.addEmployee(emp2);
        db.addEmployee(emp3);

        System.out.println("--- Employee Details ---");
        emp1.GetEmployeeDetails();
        emp2.GetEmployeeDetails();

        System.out.println("--- Generating Payslip for Employee 102 ---");
        System.out.println(db.showPaySlip(102));

        System.out.println("--- Deleting Employee 101 ---");
        boolean isDeleted = db.deleteEmployee(101);
        System.out.println("Employee 101 deleted: " + isDeleted + "\n");

        System.out.println("--- Generating Payslip for Employee 101 ---");
        System.out.println(db.showPaySlip(101));
    }
}