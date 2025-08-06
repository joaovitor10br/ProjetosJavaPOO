import java.util.Scanner;

public class Teste {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the name: ");
        String my_name = scanner.next();
        System.out.println("Enter the age: ");
        int my_age = scanner.nextInt();
        System.out.println("Enter the salary: ");
        int my_salary = scanner.nextInt();

        Man man = new Man(my_name, my_age, my_salary);
        man.show_person_details();
        man.task();
    }
}
