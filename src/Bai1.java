import java.util.HashMap;
import java.util.Map;

class Product1 {
    private String id;
    private String name;
    private double price;

    public Product1(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

class Customer1 {
    private String name;
    private String email;
    private String address;

    public Customer1(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
}

class Order1 {
    private String orderId;
    private Customer1 customer;
    private Map<Product1, Integer> products;
    private double totalAmount;

    public Order1(String orderId, Customer1 customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = new HashMap<>();
    }

    public void addProduct(Product1 product, int quantity) {
        products.put(product, products.getOrDefault(product, 0) + quantity);
    }

    public String getOrderId() { return orderId; }
    public Customer1 getCustomer() { return customer; }
    public Map<Product1, Integer> getProducts() { return products; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}

class OrderCalculator1 {
    public double calculateTotal(Order1 order) {
        double total = 0;
        for (Map.Entry<Product1, Integer> entry : order.getProducts().entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        order.setTotalAmount(total);
        return total;
    }
}

class OrderRepository1 {
    public void save(Order1 order) {
        System.out.println("Đã lưu đơn hàng " + order.getOrderId());
    }
}

class EmailService1 {
    public void sendConfirmationEmail(Order1 order) {
        System.out.println("Đã gửi email đến " + order.getCustomer().getEmail() +
                ": Đơn hàng " + order.getOrderId() + " đã được tạo");
    }
}

public class Bai1 {

    public static void main(String[] args) {
        System.out.println("Tạo sản phẩm: SP01 - Laptop - 15000000, SP02 - Chuột - 300000");
        Product1 p1 = new Product1("SP01", "Laptop", 15000000);
        Product1 p2 = new Product1("SP02", "Chuột", 300000);
        System.out.println("Đã thêm sản phẩm SP01, SP02\n");

        System.out.println("Tạo khách hàng: Nguyễn Văn A - a@example.com");
        Customer1 customer = new Customer1("Nguyễn Văn A", "a@example.com", "Hà Nội");
        System.out.println("Đã thêm khách hàng\n");

        System.out.println("Tạo đơn hàng: SP01 (1 cái), SP02 (2 cái)");
        Order1 order = new Order1("ORD001", customer);
        order.addProduct(p1, 1);
        order.addProduct(p2, 2);
        System.out.println("Đơn hàng " + order.getOrderId() + " được tạo\n");

        System.out.println("Tính tổng tiền");
        OrderCalculator1 calculator = new OrderCalculator1();
        double total = calculator.calculateTotal(order);
        System.out.printf("Tổng tiền: %.0f\n\n", total);

        System.out.println("Lưu đơn hàng");
        OrderRepository1 repository = new OrderRepository1();
        repository.save(order);
        System.out.println();

        System.out.println("Gửi email xác nhận");
        EmailService1 emailService = new EmailService1();
        emailService.sendConfirmationEmail(order);
    }
}