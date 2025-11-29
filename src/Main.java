import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double balance = 2500.00;
        Scanner scanner = new Scanner(System.in);
        int option = 0;
        String menu = """
                ***********************
                Operations
                1- Check balance
                2- Deposit amount
                3- Transfer amount
                4- Exit
                Enter the desired option:""";


        System.out.printf("""
                ***********************
                Customer initial data:
                Name: Pedro Estrela
                Account type: Checking
                Initial balance: $%.2f
                %s""", balance, menu);
        while (option != 4) {
            option = scanner.nextInt();


            // if to print the sold.
            if (option == 1) {
                System.out.printf("""
                        Your balance is $%.2f
                        %s""", balance, menu);
                //If to do a deposit
            } else if (option == 2) {
                System.out.println("Enter the amount you wish to deposit:");
                double deposit = scanner.nextDouble();
                balance = balance + deposit;
                System.out.printf("""
                        The amount of $%.2f has been deposited. Your balance is now $%.2f.
                        %s
                        """, deposit, balance, menu);
                //if to do a withdraw
            } else if (option == 3) {
                System.out.println("Enter the amount you wish to withdraw:");
                double withdrawal = scanner.nextDouble();
                //if to refuse if the balance is less than the withdraw.
                if (withdrawal > balance) {
                    System.out.println("You do not have sufficient funds for this transfer. \n" + menu);
                } else {
                    balance = balance - withdrawal;
                    System.out.printf("""
                            The amount of $%.2f has been withdrawn. Your balance is now $%.2f.
                            %s""", withdrawal, balance, menu);
                }
                //if to show a mensage to exit.
            } else if (option == 4) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Select a valid option! \n" + menu);
            }
        }

    }
}
