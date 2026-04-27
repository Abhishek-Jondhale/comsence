import java.util.Scanner;

public class Mark {
    String name;
    int age;
    int rollNumber;
    int Math, Chemistry, English, Physics, Biology, Marathi;
    double total, percentage;

    Scanner sc = new Scanner(System.in);

    void getStudentDetails() {
        System.out.println("****************************************************");
        System.out.println("                STUDENT DETAILS");
        System.out.println("****************************************************");
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();
        System.out.print("Enter Student Age: ");
        age = sc.nextInt();
        System.out.print("Enter Student Roll Number: ");
        rollNumber = sc.nextInt();
    }

    void getMarks() {
        System.out.println("****************************************************");
        System.out.println("                STUDENT MARKS");
        System.out.println("****************************************************");
        System.out.print("Enter marks of Math: ");
        Math = sc.nextInt();
        System.out.print("Enter marks of Chemistry: ");
        Chemistry = sc.nextInt();
        System.out.print("Enter marks of English: ");
        English = sc.nextInt();
        System.out.print("Enter marks of Physics: ");
        Physics = sc.nextInt();
        System.out.print("Enter marks of Biology: ");
        Biology = sc.nextInt();
        System.out.print("Enter marks of Marathi: ");
        Marathi = sc.nextInt();
    }

    void calculateTotalAndPercentage() {
        total = Math + Chemistry + English + Physics + Biology + Marathi;
        percentage = total / 6.0;
    }

    void displayResult() {
        System.out.println("****************************************************");
        System.out.println("                  RESULT SUMMARY");
        System.out.println("****************************************************");
        System.out.println("Math           : " + Math);
        System.out.println("Chemistry      : " + Chemistry);
        System.out.println("English        : " + English);
        System.out.println("Physics        : " + Physics);
        System.out.println("Biology        : " + Biology);
        System.out.println("Marathi        : " + Marathi);
        System.out.println("----------------------------------------------------");
        System.out.println("TOTAL MARKS    : " + total);
       System.out.println("PERCENTAGE     : " + percentage);

        if (Math < 35 || Chemistry < 35 || English < 35 || Physics < 35 || Biology < 35 || Marathi < 35) {
            System.out.println("CLASS          : Fail");
        } else
        if (percentage < 35) {
            System.out.println("CLASS          : Fail");
        } else if (percentage >= 35 && percentage < 60) {
            System.out.println("CLASS          : Second Class");
        } else if (percentage >= 60 && percentage <= 90) {
            System.out.println("CLASS          : First Class");
        } else {
            System.out.println("CLASS          : Distinction");
        }
        System.out.println("****************************************************");
    }

    
    public static void main(String[] args) {
        Mark obj = new Mark();
        obj.getStudentDetails();       
        obj.getMarks();                
        obj.calculateTotalAndPercentage(); 
        obj.displayResult();           
    }
}
