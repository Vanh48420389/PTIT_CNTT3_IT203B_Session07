import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Product5 {
    private String id;
    private String name;
    private double price;
    private String category;

    public Product5(String id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
}

class Customer5 {
    private String name;
    private String email;
    private String phone;

    public Customer5(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}

class OrderItem5 {
    private Product5 product;
    private int quantity;

    public OrderItem5(Product5 product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product5 getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return product.getPrice() * quantity; }
}

interface DiscountStrategy5 {
    String getName();
    double applyDiscount(double totalAmount);
}

class PercentageDiscount5 implements DiscountStrategy5 {
    private String name;
    private double percentage;

    public PercentageDiscount5(String name, double percentage) {
        this.name = name;
        this.percentage = percentage;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * percentage / 100;
    }
}

class FixedDiscount5 implements DiscountStrategy5 {
    private String name;
    private double discountAmount;

    public FixedDiscount5(String name, double discountAmount) {
        this.name = name;
        this.discountAmount = discountAmount;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double applyDiscount(double totalAmount) {
        return Math.min(totalAmount, discountAmount);
    }
}

class HolidayDiscount5 implements DiscountStrategy5 {
    private String name;
    private double percentage;

    public HolidayDiscount5(String name, double percentage) {
        this.name = name;
        this.percentage = percentage;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * percentage / 100;
    }
}

interface PaymentMethod5 {
    String getName();
    void processPayment(double amount);
}

class CODPayment5 implements PaymentMethod5 {
    @Override
    public String getName() { return "COD"; }

    @Override
    public void processPayment(double amount) { }
}

class CreditCardPayment5 implements PaymentMethod5 {
    @Override
    public String getName() { return "Thẻ tín dụng"; }

    @Override
    public void processPayment(double amount) { }
}

class MomoPayment5 implements PaymentMethod5 {
    @Override
    public String getName() { return "MoMo"; }

    @Override
    public void processPayment(double amount) { }
}

class VNPayPayment5 implements PaymentMethod5 {
    @Override
    public String getName() { return "VNPay"; }

    @Override
    public void processPayment(double amount) { }
}

class ZaloPayPayment5 implements PaymentMethod5 {
    @Override
    public String getName() { return "ZaloPay"; }

    @Override
    public void processPayment(double amount) { }
}

interface OrderRepository5 {
    void save(Order5 order);
    List<Order5> findAll();
}

class FileOrderRepository5 implements OrderRepository5 {
    private List<Order5> orders = new ArrayList<>();

    @Override
    public void save(Order5 order) {
        orders.add(order);
        System.out.println("Đã lưu đơn hàng " + order.getId());
    }

    @Override
    public List<Order5> findAll() {
        return orders;
    }
}

interface NotificationService5 {
    void send(String message, Customer5 customer);
}

class EmailNotification5 implements NotificationService5 {
    @Override
    public void send(String message, Customer5 customer) {
        System.out.println("Đã gửi email xác nhận");
    }
}

class Order5 {
    private String id;
    private Customer5 customer;
    private List<OrderItem5> items;
    private DiscountStrategy5 discountStrategy;
    private PaymentMethod5 paymentMethod;

    public Order5(String id, Customer5 customer) {
        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    public void addItem(OrderItem5 item) {
        items.add(item);
    }

    public void setDiscountStrategy(DiscountStrategy5 discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void setPaymentMethod(PaymentMethod5 paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getId() { return id; }
    public Customer5 getCustomer() { return customer; }
    public List<OrderItem5> getItems() { return items; }
    public DiscountStrategy5 getDiscountStrategy() { return discountStrategy; }
    public PaymentMethod5 getPaymentMethod() { return paymentMethod; }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem5 item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public double calculateDiscountAmount() {
        if (discountStrategy == null) return 0;
        return discountStrategy.applyDiscount(calculateTotal());
    }

    public double calculateFinalAmount() {
        return calculateTotal() - calculateDiscountAmount();
    }
}

class InvoiceGenerator5 {
    public void generateInvoice(Order5 order) {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("=== HÓA ĐƠN ===");
        System.out.println("Khách: " + order.getCustomer().getName());
        for (OrderItem5 item : order.getItems()) {
            System.out.println(item.getProduct().getId() + " - Số lượng: " + item.getQuantity() +
                    " - Đơn giá: " + df.format(item.getProduct().getPrice()).replace(',', '.') +
                    " - Thành tiền: " + df.format(item.getTotalPrice()).replace(',', '.'));
        }
        System.out.println("Tổng tiền: " + df.format(order.calculateTotal()).replace(',', '.'));
        System.out.println("Giảm giá: " + df.format(order.calculateDiscountAmount()).replace(',', '.'));
        System.out.println("Cần thanh toán: " + df.format(order.calculateFinalAmount()).replace(',', '.'));
    }
}

class OrderService5 {
    private OrderRepository5 repository;
    private NotificationService5 notificationService;
    private InvoiceGenerator5 invoiceGenerator;

    public OrderService5(OrderRepository5 repository, NotificationService5 notificationService, InvoiceGenerator5 invoiceGenerator) {
        this.repository = repository;
        this.notificationService = notificationService;
        this.invoiceGenerator = invoiceGenerator;
    }

    public void processOrder(Order5 order) {
        invoiceGenerator.generateInvoice(order);
        if (order.getPaymentMethod() != null) {
            order.getPaymentMethod().processPayment(order.calculateFinalAmount());
        }
        repository.save(order);
        notificationService.send("Đơn hàng đã được tạo", order.getCustomer());
    }

    public void displayAllOrders() {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("\nDanh sách đơn hàng:");
        for (Order5 order : repository.findAll()) {
            System.out.println(order.getId() + " - " + order.getCustomer().getName() + " - " + df.format(order.calculateFinalAmount()).replace(',', '.'));
        }
    }

    public void calculateTotalRevenue() {
        DecimalFormat df = new DecimalFormat("#,###");
        double revenue = 0;
        for (Order5 order : repository.findAll()) {
            revenue += order.calculateFinalAmount();
        }
        System.out.println("\nTổng doanh thu: " + df.format(revenue).replace(',', '.'));
    }
}

public class Bai5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderRepository5 repository = new FileOrderRepository5();
        NotificationService5 notificationService = new EmailNotification5();
        InvoiceGenerator5 invoiceGenerator = new InvoiceGenerator5();
        OrderService5 orderService = new OrderService5(repository, notificationService, invoiceGenerator);

        Map<String, Product5> products = new HashMap<>();
        Map<String, Customer5> customers = new HashMap<>();
        List<DiscountStrategy5> discountStrategies = new ArrayList<>();
        List<PaymentMethod5> paymentMethods = new ArrayList<>();

        discountStrategies.add(new PercentageDiscount5("10%", 10));
        discountStrategies.add(new PercentageDiscount5("15%", 15));

        paymentMethods.add(new CODPayment5());
        paymentMethods.add(new CreditCardPayment5());
        paymentMethods.add(new MomoPayment5());

        int orderCounter = 1;

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Thêm khách hàng mới");
            System.out.println("3. Tạo đơn hàng mới");
            System.out.println("4. Xem danh sách đơn hàng");
            System.out.println("5. Tính tổng doanh thu");
            System.out.println("6. Thêm phương thức thanh toán mới");
            System.out.println("7. Thêm chiến lược giảm giá mới");
            System.out.println("8. Thoát");
            System.out.print("Chọn: ");

            int choice = 0;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Mã SP: ");
                    String pId = scanner.nextLine();
                    System.out.print("Tên SP: ");
                    String pName = scanner.nextLine();
                    System.out.print("Giá: ");
                    double pPrice = Double.parseDouble(scanner.nextLine());
                    System.out.print("Danh mục: ");
                    String pCat = scanner.nextLine();
                    products.put(pId, new Product5(pId, pName, pPrice, pCat));
                    System.out.println("Đã thêm sản phẩm " + pId);
                    break;
                case 2:
                    System.out.print("Tên KH: ");
                    String cName = scanner.nextLine();
                    System.out.print("Email: ");
                    String cEmail = scanner.nextLine();
                    System.out.print("Điện thoại: ");
                    String cPhone = scanner.nextLine();
                    customers.put(cName, new Customer5(cName, cEmail, cPhone));
                    System.out.println("Đã thêm khách hàng");
                    break;
                case 3:
                    if (customers.isEmpty() || products.isEmpty()) {
                        System.out.println("Cần có ít nhất 1 khách hàng và 1 sản phẩm.");
                        break;
                    }
                    System.out.print("Tên khách hàng: ");
                    String orderCustomerName = scanner.nextLine();
                    Customer5 orderCustomer = customers.get(orderCustomerName);
                    if (orderCustomer == null) {
                        System.out.println("Không tìm thấy khách hàng.");
                        break;
                    }

                    String orderId = String.format("ORD%03d", orderCounter++);
                    Order5 order = new Order5(orderId, orderCustomer);

                    while (true) {
                        System.out.print("Mã SP (Nhập 'done' để hoàn tất chọn SP): ");
                        String spId = scanner.nextLine();
                        if (spId.equalsIgnoreCase("done")) break;
                        Product5 prod = products.get(spId);
                        if (prod != null) {
                            System.out.print("Số lượng: ");
                            int qty = Integer.parseInt(scanner.nextLine());
                            order.addItem(new OrderItem5(prod, qty));
                        } else {
                            System.out.println("Không tìm thấy mã SP.");
                        }
                    }

                    System.out.println("Chọn giảm giá:");
                    for (int i = 0; i < discountStrategies.size(); i++) {
                        System.out.println((i + 1) + ". " + discountStrategies.get(i).getName());
                    }
                    System.out.print("Chọn: ");
                    int discountChoice = Integer.parseInt(scanner.nextLine());
                    order.setDiscountStrategy(discountStrategies.get(discountChoice - 1));

                    System.out.println("Chọn thanh toán:");
                    for (int i = 0; i < paymentMethods.size(); i++) {
                        System.out.println((i + 1) + ". " + paymentMethods.get(i).getName());
                    }
                    System.out.print("Chọn: ");
                    int paymentChoice = Integer.parseInt(scanner.nextLine());
                    order.setPaymentMethod(paymentMethods.get(paymentChoice - 1));

                    orderService.processOrder(order);
                    break;
                case 4:
                    orderService.displayAllOrders();
                    break;
                case 5:
                    orderService.calculateTotalRevenue();
                    break;
                case 6:
                    System.out.print("Nhập tên phương thức thanh toán mới (ví dụ: ZaloPay): ");
                    String newPayment = scanner.nextLine();
                    if (newPayment.equalsIgnoreCase("ZaloPay")) {
                        paymentMethods.add(new ZaloPayPayment5());
                    } else {
                        paymentMethods.add(new PaymentMethod5() {
                            @Override
                            public String getName() { return newPayment; }
                            @Override
                            public void processPayment(double amount) { }
                        });
                    }
                    System.out.println("Đã thêm phương thức thanh toán " + newPayment);
                    break;
                case 7:
                    System.out.print("Nhập tên giảm giá mới (ví dụ: VIP 20%): ");
                    String newDiscountName = scanner.nextLine();
                    System.out.print("Phần trăm giảm: ");
                    double newDiscountPercent = Double.parseDouble(scanner.nextLine());
                    discountStrategies.add(new PercentageDiscount5(newDiscountName, newDiscountPercent));
                    System.out.println("Đã thêm chiến lược giảm giá");
                    break;
                case 8:
                    System.out.println("Đã thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}