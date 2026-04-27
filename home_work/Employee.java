import java.util.Scanner;

public class Employee {
    static final String cName = "      THE BAAP COMPANY";
    static final String compAddress = "   Paregoan, Ahilayanagar, MH, IND";

    int empId;
    String empName;
    String contact;
    String department;
    String designation;
    String grade;
    double basicSalary;

    double calculateGrossSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.50;
        double pf = basicSalary * 0.11;
        double allowances;

        switch (grade) {
            case "A":
            case "a":
                allowances = 1700;
                break;
            case "B":
            case "b":
                allowances = 1500;
                break;
            case "C":
            case "c":
                allowances = 1200;
                break;
            default:
                allowances = 0;
        }

        return basicSalary + hra + da + allowances - pf;
    }

    void displayDetails() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.50;
        double pf = basicSalary * 0.11;
        double grossSalary = calculateGrossSalary();

        System.out.println("************************************");
        System.out.println(cName);
        System.out.println(compAddress);
        System.out.println("************************************");
        System.out.println(empId + "          " + empName);
        System.out.println(contact + "    " + designation + ", " + department);
        System.out.println("************************************");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Grade : " + grade);
        System.out.println("DA : " + da);
        System.out.println("HRA : " + hra);
        System.out.println("PF : " + pf);
        System.out.println("************************************");
        System.out.println("GROSS SALARY : " + grossSalary);
        System.out.println("************************************");
    }

    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int empId = ab.nextInt();
        ab.nextLine(); 
        System.out.print("Enter Employee Name: ");
        String empName = ab.nextLine();
        System.out.print("Enter Contact Number: ");
        String contact = ab.nextLine();
        System.out.print("Enter Department: ");
        String department = ab.nextLine();
        System.out.print("Enter Designation: ");
        String designation = ab.nextLine();
        System.out.print("Enter Grade (A/B/C): ");
        String grade = ab.nextLine();
        System.out.print("Enter Basic Salary: ");
        double basicSalary = ab.nextDouble();

        Employee employee = new Employee();
        employee.empId = empId;
        employee.empName = empName;
        employee.contact = contact;
        employee.department = department;
        employee.designation = designation;
        employee.grade = grade;
        employee.basicSalary = basicSalary;

        employee.displayDetails();
    }
}
