package Assignmet1;

import java.util.Scanner;

public class Student {
    String name;
    int ID;
    double Grade1;
    double Grade2;
    double Grade3;


    public Student(String name, double grade1, int ID, double grade2, double grade3) {
        this.name = name;
        Grade1 = grade1;
        this.ID = ID;
        Grade2 = grade2;
        Grade3 = grade3;
    }
    /**
     * Calculates the average of the three grades.
     */
    public  double calculateAverage()
    {
        double sum=0 ;
        double avg;
        sum = Grade1  + Grade2 + Grade3;
        avg = sum/3;
        return avg;
    }
    /**
     * @return true if the student passed, false if failed
     */
    public boolean IsPassed()
    {
        return (calculateAverage() >= 50) ;
    }
    /**
     * Prints the student's info, average, and result (pass/fail).
     */
    void displayInfo()
    {
        System.out.println("Name: " + name);
        System.out.println("ID: " + ID);
        System.out.println("Avarge: " + calculateAverage());
        if (IsPassed()) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
        System.out.println("-------------------------");
    }
    /**
     * Main program to input 3 students and display their results.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student[] students = new Student[3];

        for(int i=0 ; i<students.length ;i++)
        {
            System.out.println("Enter information for student "+(i+1));
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Grade1: ");
            double Grade1 = Double.parseDouble(scanner.nextLine());
            System.out.print("Grade2: ");
            double Grade2 = Double.parseDouble(scanner.nextLine());
            System.out.print("Grade3: ");
            double Grade3 = Double.parseDouble(scanner.nextLine());
            students[i] = new Student(name, Grade1, id,   Grade2,  Grade3);

        }
        System.out.println("====== Student Results ======");
        for(int i=0 ; i<students.length ;i++)
            {
                 students[i].displayInfo();

             }

    }
}
