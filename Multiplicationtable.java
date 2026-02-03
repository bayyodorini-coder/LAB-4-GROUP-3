import java.util.Scanner;

public class Multiplicationtable {
    static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=input.nextInt();
        for (int i=1; i<=12;i++){
            System.out.println(n+"*"+i+"="+(n*i));
        }
    }
}
