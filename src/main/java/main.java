import java.util.Scanner;

public class main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);



        System.out.print("Enter your name: ");
        String name = sc.nextLine();


        System.out.print("Enter your age: ");
        int age = sc.nextInt();


        System.out.print("What is your previous GPA: ");
        double gpa = sc.nextDouble();


        System.out.println("Are you a student?: (true/false)");
        boolean isStudent = sc.nextBoolean();

        System.out.println("\n\nHello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your GPA is " + gpa);
        if(isStudent){
            System.out.println("You are currently enrolled as a student.");
        }
        else{
            System.out.println("You are not a student.");
        }





        /* COMMON ISSUES
        //  ACCEPTING A DOUBLE OR INTEGER AND THEN ACCEPTING A STRING

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();


        // Must use sc.nextLine(); after inputting an integer first to clear the input buffer
        // Integers leave a \n in the input buffer and using that as their input
        System.out.print("Enter your favorite color: ");
        String color = sc.nextLine();

        System.out.println("Your age is " + age + " years old.");
        System.out.println("Your favorite color is " + color);


         */


        /*
        // CALCULATE AREA OF A RECTANGLE
        double width = 0;
        double height = 0;
        double area = 0;

        System.out.print("Enter a width: ");
        width = sc.nextDouble();


        System.out.print("Enter a height: ");
        height = sc.nextDouble();


        area = width * height;
        System.out.println("The area of the rectangle is: " + area + "cm²");
         */



        // If you don't close your scanner, it can lead to unexpected behavior
        sc.close();
    }
}
