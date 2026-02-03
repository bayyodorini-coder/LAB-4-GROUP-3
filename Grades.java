import java.util.Scanner;

public class Grades {
   public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
            System.out.println("Enter the marks of student(0to100)");
    double marks = x.nextDouble();
        if (marks >= 70 && marks<=100) {
        System.out.println("graded A");
    }else if (marks>=60 && marks<=69) {
        System.out.println("grade B");
    }else if (marks>=50 && marks<=59) {
        System.out.println("grade C");
    }else if (marks>=40 && marks<=49) {
        System.out.println("grade D");
    }else if (marks<40) {
        System.out.println("grade F");
    }else {
            System.out.println("invard");
        }
    }
}