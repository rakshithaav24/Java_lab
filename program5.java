package mypack;

public class MyPackageClass {

    public void displayMessage() {
        System.out.println("Hello from MyPackageClass in mypack package!");
    }

    public static int addNumbers(int a, int b) {
        return a + b;
    }
}
import mypack.MyPackageClass;

public class PackageDemo {

    public static void main(String[] args) {

        MyPackageClass obj = new MyPackageClass();

        obj.displayMessage();

        int result = MyPackageClass.addNumbers(5, 3);

        System.out.println("Result of adding numbers: " + result);
    }
}