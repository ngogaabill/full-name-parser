import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your name:");
        String fullName = scanner.nextLine().trim();//clean first and trailing spaces

        String[] nameParts = fullName.split(" ");//store parts of the names into an array of strings
        String firstName = "";
        String middleName = "(None)";
        String lastName = "";
        if (nameParts.length == 2) {
            firstName = nameParts[0];
            lastName = nameParts[1];
            System.out.println("First Name: " + firstName);
            System.out.println("Middle Name: " + middleName);
            System.out.println("Last Name: " + lastName);
        } else if (nameParts.length == 3) {
            firstName = nameParts[0];
            middleName = nameParts[1];
            lastName = nameParts[2];
            System.out.println("First Name: " + firstName);
            System.out.println("Middle Name: " + middleName);
            System.out.println("Last Name: " + lastName);
        } else {
            System.out.println("Write names in three Name format F/M/L");
        }
    }
}