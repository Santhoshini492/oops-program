class Employee {

   
    static String companyName = "Tech Solutions";
    static int employeeCount = 0;

   
    int employeeId;
    String employeeName;

  
    Employee(String name) {
        employeeName = name;
        employeeId = ++employeeCount;  // auto ID
    }

    
    static int getEmployeeCount() {
        return employeeCount;
    }

    
    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Company Name: " + companyName);
    }
}

public class EmployeeMain {
    public static void main(String[] args) {

        Employee e1 = new Employee("Rahul");
        Employee e2 = new Employee("Anita");
        Employee e3 = new Employee("Kiran");

        e1.displayEmployee();
        System.out.println();

        e2.displayEmployee();
        System.out.println();

        e3.displayEmployee();
        System.out.println();

     
        System.out.println("Total Employees: " + Employee.getEmployeeCount());
    }
}
