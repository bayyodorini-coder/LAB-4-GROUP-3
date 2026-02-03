import java.util.Scanner;

public class EvenOdd {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter number: ");
        int a=scanner.nextInt();
        String result=(a%2==0)? "Even" : "Odd";
        System.out.println("Number is "+result);
    }
}
