class CreditPaymentService {
    public double calculate(double amount, double interestRate, int months) {
        double monthlyRate = interestRate / 12 / 100; // годовая ставка в процент и делим на 12
        double payment = (amount * (monthlyRate * Math.pow(1 + monthlyRate, months))) / (Math.pow(1 + monthlyRate, months) - 1);
        return payment;
    }
}