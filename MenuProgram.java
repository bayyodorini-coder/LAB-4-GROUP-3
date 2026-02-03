import java.time.Year;
import java.util.Scanner;

public class MenuProgram {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Say Hello");
            System.out.println("2. Show Current Year");
            System.out.println("3. Exit");
            System.out.println("choose");
            choice=scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Hello");
                    break;
                case 2:{
                    Year year=Year.now();
                    System.out.println("Year: "+year.now().getValue());}
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            } while (choice!=3);
        }
    }

