import java.util.Scanner;

public class MIDTERMS {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int ch;

        do {
            System.out.println("\n1.PROFILE");
            System.out.println("2.GRADE");
            System.out.println("3.BANK");
            System.out.println("4.STUDENTS");
            System.out.println("5.OPERATORS");
            System.out.println("6.EXIT");

            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.println("Name: STEPHEN L. PONDALES");
                    System.out.println("Age: 20");
                    System.out.println("Course: COMPUTER SCIENCE");
                    break;

                case 2:
                    System.out.print("Grade: ");
                    int g = sc.nextInt();
                    System.out.println(g >= 75 ? "PASSED" : "FAILED");
                    break;

                case 3:
                    double balance = 1000;

                    while (true) {
                        System.out.println("\n===== MINI BANKING SYSTEM =====");
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Exit");
                        System.out.print("Enter your choice: ");

                        int userChoice = sc.nextInt();

                        switch (userChoice) {
                            case 1:
                                System.out.print("Enter deposit: ");
                                double depositAmount = sc.nextDouble();
                                if (depositAmount > 0) {
                                    balance += depositAmount;
                                    System.out.println("Balance: " + balance);
                                } else {
                                    System.out.println("Invalid amount.");
                                }
                                break;

                            case 2:
                                System.out.print("Enter withdraw: ");
                                double withdrawAmount = sc.nextDouble();
                                if (withdrawAmount > 0 && withdrawAmount <= balance) {
                                    balance -= withdrawAmount;
                                    System.out.println("Balance: " + balance);
                                } else {
                                    System.out.println("Invalid or insufficient balance.");
                                }
                                break;

                            case 3:
                                System.out.println("Balance: " + balance);
                                break;

                            case 4:
                                System.out.println("Exiting Bank...");
                                break;

                            default:
                                System.out.println("Invalid input.");
                        }

                        if (userChoice == 4) break;
                    }
                    break;

                case 4:
                    String[] students = {"RUBEN", "KENJIE", "KAIZAN", "JRVEN"};
                    for (int i = 0; i < students.length; i++) {
                        System.out.println(students[i]);
                    }
                    break;

                case 5:
                    System.out.print("Enter 2 number: ");
                    double x = sc.nextDouble();
                    double y = sc.nextDouble();

                    System.out.println("PLUS= " + (x + y));
                    System.out.println("MINUS=" + (x - y));
                    System.out.println("MULTIPLY= " + (x * y)); 
                                        
                    if (y != 0)
                        System.out.println("DIVIDE= " + (x / y));
                    else
                        System.out.println("DIVIDE= Err");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (ch != 6);
    }
}
