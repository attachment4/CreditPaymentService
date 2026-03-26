public class CreditPaymentCalc {
    public int calculate(double amount, double annualRate, int years) {
        double monthlyRate = annualRate / 12;
        int months = years * 12;
        double mothlyPayment = amount * (
                (monthlyRate * Math.pow(1 + monthlyRate, months)) /
                        (Math.pow(1 + monthlyRate, months) - 1)
        );

        return (int) mothlyPayment;
    }
}
