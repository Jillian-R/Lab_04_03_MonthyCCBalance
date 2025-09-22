//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int creditCardBalance = 5000;
        double interestRate = .17;
        double intDueOneMonth = creditCardBalance * interestRate;
        double totalBalanceWithInterest = creditCardBalance + intDueOneMonth;
        double intDueMonthTwo = totalBalanceWithInterest * interestRate;
        System.out.println("The interest due after one month is" + " " + intDueOneMonth);
        System.out.println("The interest due after two months is" + " " + intDueMonthTwo);
    }
}