

import java.util.Scanner;

public class loopwhile {

        public static void main(String[] args) {
            double balance = 1000.0;  // Initial balance
            double withdrawalAmount;

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Enter the amount to withdraw: ");
                withdrawalAmount = scanner.nextDouble();

                // Check if the withdrawal amount is greater than the available balance
                if (withdrawalAmount>0)
                    if (withdrawalAmount > balance) {
                    System.out.println("Insufficient funds. Please enter a smaller amount.");
                } else {
                    balance -= withdrawalAmount;
                    System.out.println("Withdrawal successful. Remaining balance: " + balance);
                    break;  // Exit the loop after successful withdrawal
                }
            }

            scanner.close();
        }
    }


