import java.util.Scanner;

public class Employee {

    Scanner sc=new Scanner(System.in);
    private int id;
    private String name;
    private String department;
    private TrainingModule trainingModule;
    public Employee() {}

    TrainingModule tr=new TrainingModule("Java Basics",10);
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        //this.trainingModule = trainingModule;
    }
    public static class EmployeeUtils{
        public static void  booleanValidId(String id){
            System.out.println("Valid ID :" + id.matches("\\d{5}"));
        }

    }
    public void showDetails(){
        System.out.print("Enter Employee ID : ");
        id=sc.nextInt();

        System.out.print("Enter Employee Name : ");
        name=sc.next();

        System.out.print("Enter Employee Department : ");
        department=sc.next();
        System.out.println("Employee Info : ");
        System.out.println("Name: "+ name+" | ID: " +id+ "| Department: " +department);
        System.out.print("Enter Training Module : "+  tr);
        System.out.println();
        EmployeeUtils.booleanValidId(Integer.toString(id));


    }


    public int calculateBonus(int base){
       return base/10;
    }
    public int calculateBonus(int base, int rating){
        return base/rating;
    }
}
