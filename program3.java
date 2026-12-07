import java.util.Scanner;

class Student
{
    String usn, name, branch;
    long phone;

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student s[] = new Student[n];

        for(int i = 0; i < n; i++)
        {
            s[i] = new Student();

            System.out.println("\nEnter details of student " + (i+1));

            System.out.print("Enter USN: ");
            s[i].usn = sc.next();

            System.out.print("Enter Name: ");
            s[i].name = sc.next();

            System.out.print("Enter Branch: ");
            s[i].branch = sc.next();

            System.out.print("Enter Phone: ");
            s[i].phone = sc.nextLong();
        }

        System.out.println("\n----- Student Details -----");

        for(int i = 0; i < n; i++)
        {
            System.out.println("\nStudent " + (i+1));
            System.out.println("USN: " + s[i].usn);
            System.out.println("Name: " + s[i].name);
            System.out.println("Branch: " + s[i].branch);
            System.out.println("Phone: " + s[i].phone);
        }

        sc.close();
    }
} 