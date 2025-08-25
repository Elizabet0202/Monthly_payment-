public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        double amount = 1_000_000; // сумма кредита
        double interestRate = 9.99; // годовая процентная ставка
        int months = 12; // срок кредита в месяцах

        double payment1 = service.calculate(amount, interestRate, months);
        System.out.printf("Ежемесячный платёж на 12 месяцев: %.2f%n", payment1);

        months = 24; // срок кредита в месяцах
        double payment2 = service.calculate(amount, interestRate, months);
        System.out.printf("Ежемесячный платёж на 24 месяца: %.2f%n", payment2);

        months = 36; // срок кредита в месяцах
        double payment3 = service.calculate(amount, interestRate, months);
        System.out.printf("Ежемесячный платёж на 36 месяцев: %.2f%n", payment3);
    }
}