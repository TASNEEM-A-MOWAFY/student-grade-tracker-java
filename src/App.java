import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
public class App {
    public static void AddStudent(ArrayList<String> names, ArrayList<Integer> grades){

        boolean valid = true;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Name of the student: ");
        String name = input.nextLine();
        names.add(name);
        while (valid) {
        try{System.out.println("Enter the Grade of the student: ");
        int grade = input.nextInt();
        grades.add(grade);
            valid = false;
            }
            catch(InputMismatchException e){
                System.out.println("Not a valid input");
                input.next();
                
            }
        }
            
        System.out.println("Would you like to add another student? (yes/no)");
        String answer = input.next();
        while (answer.equals("yes")) {
            AddStudent(names, grades);
            System.out.println("Would you like to add another student? (yes/no)");
            answer = input.next();
        }
        if (answer.equals("no")) {
            System.out.println("Thank you for adding students");
        } else {
            System.out.println("Invalid input");
        }
        
    }
    public static void listnames(ArrayList<String> names){
        for (int i = 0; i < names.size(); i++){
            System.out.println(names.get(i));
        }
    }
    public static void Average(ArrayList<Integer> grades){
        int sum = 0;
        try{
          for (int i = 0; i < grades.size(); i++){
              sum += grades.get(i);
          }
          double average = sum/grades.size();
          System.out.println("The average is: " + average);
        }

        catch (ArithmeticException e){
            System.out.println("Cannot Calculate average of 0 students");
        }
    }

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>();
        ArrayList<Integer> grades = new ArrayList<Integer>();

        AddStudent(names, grades);
        listnames(names);
        Average(grades);

        




    }
}
