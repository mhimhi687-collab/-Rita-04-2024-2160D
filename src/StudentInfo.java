import java.util.Scanner;

//RITA - 04/2024/2160D
public class StudentInfo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String name = input.nextLine();

        System.out.print("Enter your index number: ");
        String indexNumber = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your gender: ");
        char gender = input.next().charAt(0);

        input.nextLine();

        System.out.print("Enter your department: ");
        String department = input.nextLine();

        System.out.print("Enter your level: ");
        int level = input.nextInt();

        System.out.print("Enter your GPA: ");
        double gpa = input.nextDouble();

        String adultStatus;
        String academicClass;
        int gpaGroup;

        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }

        if (gpa >= 3.5) {
            gpaGroup = 1;
        } else if (gpa >= 3.0) {
            gpaGroup = 2;
        } else if (gpa >= 2.5) {
            gpaGroup = 3;
        } else {
            gpaGroup = 4;
        }

        switch (gpaGroup) {
            case 1:
                academicClass = "First Class";
                break;

            case 2:
                academicClass = "Second Class Upper";
                break;

            case 3:
                academicClass = "Second Class Lower";
                break;

            default:
                academicClass = "Pass";
                break;
        }

        System.out.println();
        System.out.println("---Student Profile---");
        System.out.println("Name: " + name);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);


        input.close();
    }
}