import java.util.Scanner;

//wap to take a input from user student name,age and marks
public class ques1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter student name:");
        String name=sc.nextLine();
        System.out.println("Enter student age:");
        int age=sc.nextInt();
        System.out.println("Enter student marks:");
        double marks = sc.nextDouble();
        System.out.println("student name:"+name);
        System.out.println("student age:"+age);
        System.out.println("student marks:"+marks);
    }
}
