import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {

    // Method to calculate total expenses
    public static double getTotalExpenses(ArrayList<Expense> expenses) {

        double totalExpense = 0;

        for (int i = 0; i < expenses.size(); i++) {
            totalExpense += expenses.get(i).getAmount();
        }

        return totalExpense;
    }

    // Method to calculate total income
    public static double getTotalIncome(ArrayList<Income> incomes) {

        double totalIncome = 0;

        for (int i = 0; i < incomes.size(); i++) {
            totalIncome += incomes.get(i).getAmount();
        }

        return totalIncome;
    }

    // Method to calculate profit
    public static double getProfit(double income, double expenses) {

        return income - expenses;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create ArrayLists outside the menu loop
        ArrayList<Income> incomes = new ArrayList<Income>();
        ArrayList<Expense> expenses = new ArrayList<Expense>();

        int choice = 0;

        // Keep showing the menu until the user selects 5
        while (choice != 5) {

            System.out.println("\n===== GIGFLOWLITE =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Financial Summary");
            System.out.println("5. Exit");

            System.out.println("Choose an option:");

            // Validate menu input
            try {
                choice = input.nextInt();
                input.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
                continue;
            }

            switch (choice) {

                // OPTION 1: ADD INCOME
                case 1:

                    System.out.println("You selected Add Income!");

                    String again = "yes";

                    while (again.equalsIgnoreCase("yes")) {

                        System.out.println("Enter income description:");
                        String description = input.nextLine();

                        while (description.trim().isEmpty()){

                            System.out.println("Description cannot be empty!");
                            System.out.println("Enter income description:");

                            description = input.nextLine();
                        }


                        boolean validDate = false;
                        String date = "";

                        DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("MM/dd/uuuu")
                                .withResolverStyle(ResolverStyle.STRICT);

                        while(!validDate){

                            System.out.println("Enter income date (MM/dd/yyyy):");
                            date = input.nextLine();

                            try {
                                LocalDate parsedDate = LocalDate.parse(date, formatter);

                                validDate = true;
                            } catch (DateTimeParseException e) {

                                System.out.println("Invalid date! Please use MM/dd/yyyy.");
                            }
                        }

                        boolean validAmount = false;
                        double amount = 0;

                        while(!validAmount){
                            
                            System.out.println("Enter income amount:");

                            try {
                                amount = input.nextDouble();
                                input.nextLine();

                                if (amount > 0 && Double.isFinite(amount)){
                                    validAmount = true;
                                } else {
                                    System.out.println("Amount must be greater than zero!");
                                }

                            } catch (InputMismatchException e) {

                                System.out.println("Invalid amount! Enter a number.");
                                input.nextLine();
                            }

                        }


                        // Create income object
                        Income userIncome =
                            new Income(date, description, amount);

                        // Store income in ArrayList
                        incomes.add(userIncome);

                        System.out.println("Income successfully added!");
                        userIncome.printTransaction();

                        System.out.println("Add another income? yes/no");
                        again = input.nextLine();

                        while (!again.equalsIgnoreCase("yes") &&
                               !again.equalsIgnoreCase("no")){

                                System.out.println("Please enter yes or no.");
                                again = input.nextLine();
                    }
                }

                    break;


                // OPTION 2: ADD EXPENSE
                case 2:

                    System.out.println("You selected Add Expense!");

                    String expenseAgain = "yes";

                    while (expenseAgain.equalsIgnoreCase("yes")) {

                        System.out.println("Enter expense description:");
                        String expenseDescription = input.nextLine();

                        while(expenseDescription.trim().isEmpty()){

                            System.out.println("Expense description cannot be empty!");
                            System.out.println("Enter expense description:");

                            expenseDescription =input.nextLine();
                        }

                        boolean validExpenseDate = false;
                        String expenseDate = "";

                        DateTimeFormatter expenseFormatter =
                            DateTimeFormatter.ofPattern("MM/dd/uuuu")
                                .withResolverStyle(ResolverStyle.STRICT);

                        while (!validExpenseDate){

                            System.out.println("Enter expense date (MM/dd/yyyy):");
                            expenseDate = input.nextLine();

                            try {
                                
                                LocalDate parsedExpenseDate =
                                    LocalDate.parse(expenseDate, expenseFormatter);

                                validExpenseDate = true;

                            } catch (DateTimeParseException e) {

                                System.out.println("Invalid expense date! Please use MM/dd/yyyy.");
                            }
                        }

                        boolean validExpenseAmount = false;
                        double expenseAmount = 0;

                        while(!validExpenseAmount){
                            
                            System.out.println("Enter expense amount:");

                            try {
                                expenseAmount = input.nextDouble();
                                input.nextLine();

                                if (expenseAmount > 0 && Double.isFinite(expenseAmount)){
                                    validExpenseAmount = true;
                                } else {
                                    System.out.println("Expense amount must be greater than zero!");
                                }
                            } catch (InputMismatchException e) {

                                System.out.println("Invalid expense amount! Enter a number.");
                                input.nextLine();
                            }
                        }

                        // Create expense object
                        Expense userExpense =
                            new Expense(expenseDate, expenseDescription, expenseAmount);

                        // Store expense in ArrayList
                        expenses.add(userExpense);

                        System.out.println("Expense successfully added!");
                        userExpense.printTransaction();

                        System.out.println("Add another expense? yes/no");
                        expenseAgain = input.nextLine();

                        while (!expenseAgain.equalsIgnoreCase("yes") &&
                               !expenseAgain.equalsIgnoreCase("no")){

                                System.out.println("Please enter yes or no.");
                                expenseAgain = input.nextLine();
                    }
                    }

                    break;


                // OPTION 3: VIEW TRANSACTIONS
                case 3:

                    System.out.println("You selected View Transactions!");

                    System.out.println("\n==== INCOME ====");

                    for (int i = 0; i < incomes.size(); i++) {

                        incomes.get(i).printTransaction();
                    }

                    System.out.println("\n==== EXPENSES ====");

                    for (int i = 0; i < expenses.size(); i++) {

                        expenses.get(i).printTransaction();
                    }

                    break;


                // OPTION 4: FINANCIAL SUMMARY
                case 4:

                    System.out.println("You selected Financial Summary!");

                    double totalExpenses = getTotalExpenses(expenses);
                    double totalIncome = getTotalIncome(incomes);

                    double netIncome = getProfit(totalIncome, totalExpenses);

                    System.out.println("Total Expenses: " + totalExpenses);
                    System.out.println("Total Income: " + totalIncome);
                    System.out.println("Net Income: " + netIncome);

                    break;


                // OPTION 5: EXIT
                case 5:

                    System.out.println("Goodbye! Thanks for using GigFlowLite!");

                    break;


                // INVALID OPTION
                default:

                    System.out.println("Invalid option! Please choose 1-5.");

                    break;
            }
        
        } // End of main menu loop

        input.close();

    } // End of main method

} // End of Main class