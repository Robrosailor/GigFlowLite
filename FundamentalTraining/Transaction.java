public class Transaction
{
    private String date;
    private String description;
    private double amount;

    public Transaction(String d, String desc, double amt)
    {
        date = d;
        description = desc;
        amount = amt;
    }

    public void printTransaction()
    {
        System.out.println("Date: " + date);
        System.out.println("Description: " + description);
        System.out.println("Amount: " + amount);
    }

    public double getAmount()
    {
        return amount;
    }
}