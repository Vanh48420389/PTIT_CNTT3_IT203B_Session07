import java.text.DecimalFormat;

interface DiscountStrategy {
    double applyDiscount(double totalAmount);
}

class PercentageDiscount implements DiscountStrategy {
    private double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * percentage / 100);
    }
}

class FixedDiscount implements DiscountStrategy {
    private double discountAmount;

    public FixedDiscount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount - discountAmount;
    }
}

class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount;
    }
}

class HolidayDiscount implements DiscountStrategy {
    private double percentage;

    public HolidayDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * percentage / 100);
    }
}

class OrderCalculator {
    private DiscountStrategy discountStrategy;

    public OrderCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double totalAmount) {
        return discountStrategy.applyDiscount(totalAmount);
    }
}

public class Bai2 {
    public static void main(String[] args) {
        double totalAmount = 1000000;
        DecimalFormat df = new DecimalFormat("#,###");

        OrderCalculator calculator = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Số tiền sau giảm: " + df.format(calculator.calculateTotal(totalAmount)).replace(',', '.'));

        calculator.setDiscountStrategy(new FixedDiscount(50000));
        System.out.println("Số tiền sau giảm: " + df.format(calculator.calculateTotal(totalAmount)).replace(',', '.'));

        calculator.setDiscountStrategy(new NoDiscount());
        System.out.println("Số tiền sau giảm: " + df.format(calculator.calculateTotal(totalAmount)).replace(',', '.'));

        calculator.setDiscountStrategy(new HolidayDiscount(15));
        System.out.println("Số tiền sau giảm: " + df.format(calculator.calculateTotal(totalAmount)).replace(',', '.'));
    }
}