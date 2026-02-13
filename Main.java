public class Main {

    public static void main(String[] args)
    {
        // Declarations
        double newBalanceOne;
        double newBalanceTwo;
        final double cardBalance = 5000;
        final double MONTHLY_INTEREST = 1.17;

        // Calculate interest after one and two months
        newBalanceOne = cardBalance * MONTHLY_INTEREST;
        System.out.println("Your new card balance after one month is " + newBalanceOne + ".");
        newBalanceTwo = newBalanceOne * MONTHLY_INTEREST;
        System.out.println("Your new card balance after two months is " + newBalanceTwo + ".");
        


    }
}