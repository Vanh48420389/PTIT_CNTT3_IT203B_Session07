import java.text.DecimalFormat;

interface PaymentMethod3 {
    void processPayment(double amount);
}

interface CODPayable3 {
    void processCOD(double amount);
}

interface CardPayable3 {
    void processCreditCard(double amount);
}

interface EWalletPayable3 {
    void processMomo(double amount);
}

class CODPayment3 implements PaymentMethod3, CODPayable3 {
    @Override
    public void processPayment(double amount) {
        processCOD(amount);
    }

    @Override
    public void processCOD(double amount) {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("Xử lý thanh toán COD: " + df.format(amount).replace(',', '.') + " - Thành công");
    }
}

class CreditCardPayment3 implements PaymentMethod3, CardPayable3 {
    @Override
    public void processPayment(double amount) {
        processCreditCard(amount);
    }

    @Override
    public void processCreditCard(double amount) {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + df.format(amount).replace(',', '.') + " - Thành công");
    }
}

class MomoPayment3 implements PaymentMethod3, EWalletPayable3 {
    @Override
    public void processPayment(double amount) {
        processMomo(amount);
    }

    @Override
    public void processMomo(double amount) {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("Xử lý thanh toán MoMo: " + df.format(amount).replace(',', '.') + " - Thành công");
    }
}

class PaymentProcessor3 {
    public void process(PaymentMethod3 paymentMethod, double amount) {
        paymentMethod.processPayment(amount);
    }
}

public class Bai3 {
    public static void main(String[] args) {
        PaymentProcessor3 processor = new PaymentProcessor3();

        PaymentMethod3 cod = new CODPayment3();
        processor.process(cod, 500000);

        PaymentMethod3 card = new CreditCardPayment3();
        processor.process(card, 1000000);

        PaymentMethod3 momo = new MomoPayment3();
        processor.process(momo, 750000);

        PaymentMethod3 payment = new CreditCardPayment3();
        payment = new MomoPayment3();
        processor.process(payment, 750000);
    }
}