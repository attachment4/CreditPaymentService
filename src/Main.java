public class Main {
    public static void main(String[] args) {
        CreditPaymentCalc service = new CreditPaymentCalc();
        int amount = 1_000_000;
        double annualRate = 9.99;

        System.out.println();
        System.out.println("1 year:");
        System.out.println(service.calculate(amount, annualRate, 1));

        System.out.println();
        System.out.println("2 year:");
        System.out.println(service.calculate(amount, annualRate, 2));

        System.out.println();
        System.out.println("3 year:");
        System.out.println(service.calculate(amount, annualRate, 3));

    }
}