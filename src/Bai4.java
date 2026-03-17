import java.util.ArrayList;
import java.util.List;

class Order4 {
    private String id;

    public Order4(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

interface OrderRepository4 {
    void save(Order4 order);
    List<Order4> findAll();
}

interface NotificationService4 {
    void send(String message, String recipient);
}

class FileOrderRepository4 implements OrderRepository4 {
    private List<Order4> orders = new ArrayList<>();

    @Override
    public void save(Order4 order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào file: " + order.getId());
    }

    @Override
    public List<Order4> findAll() {
        return orders;
    }
}

class DatabaseOrderRepository4 implements OrderRepository4 {
    private List<Order4> orders = new ArrayList<>();

    @Override
    public void save(Order4 order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào database: " + order.getId());
    }

    @Override
    public List<Order4> findAll() {
        return orders;
    }
}

class EmailService4 implements NotificationService4 {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi email: " + message);
    }
}

class SMSNotification4 implements NotificationService4 {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi SMS: " + message);
    }
}

class OrderService4 {
    private OrderRepository4 repository;
    private NotificationService4 notificationService;

    public OrderService4(OrderRepository4 repository, NotificationService4 notificationService) {
        this.repository = repository;
        this.notificationService = notificationService;
    }

    public void createOrder(Order4 order, String recipient) {
        repository.save(order);
        notificationService.send("Đơn hàng " + order.getId() + " đã được tạo", recipient);
    }
}

public class Bai4 {
    public static void main(String[] args) {
        OrderRepository4 fileRepo = new FileOrderRepository4();
        NotificationService4 emailService = new EmailService4();
        OrderService4 service1 = new OrderService4(fileRepo, emailService);

        Order4 order1 = new Order4("ORD001");
        service1.createOrder(order1, "customer@example.com");

        System.out.println();

        OrderRepository4 dbRepo = new DatabaseOrderRepository4();
        NotificationService4 smsService = new SMSNotification4();
        OrderService4 service2 = new OrderService4(dbRepo, smsService);

        Order4 order2 = new Order4("ORD002");
        service2.createOrder(order2, "0987654321");
    }
}