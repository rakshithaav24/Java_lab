import java.util.Scanner;

enum Department {
    CSE, ISE, ECE, MECH
}

public class DepartmentDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Department (CSE/ISE/ECE/MECH): ");
        String name = sc.next().toUpperCase();

        Department d = Department.valueOf(name);

        System.out.println("Selected Department: " + d);

        sc.close();
    }
}