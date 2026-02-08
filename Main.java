public class Main {
    public static void main(String[] args) {

        // ===== SRP =====
        Order order = new Order("Laptop", 2, 300000);
        PriceCalculator priceCalculator = new PriceCalculator();
        double total = priceCalculator.calculate(order);
        System.out.println("Total price: " + total);

        PaymentService paymentService = new PaymentService();
        paymentService.processPayment("Credit Card");

        NotificationServiceSRP notificationSRP = new NotificationServiceSRP();
        notificationSRP.send("user@mail.com");

        // ===== OCP =====
        Employee employee = new Employee("Ali", 200000, new PermanentSalary());
        System.out.println("Salary: " + employee.calculateSalary());

        // ===== ISP =====
        Printer printer = new SimplePrinter();
        printer.print("Hello ISP");

        // ===== DIP =====
        NotificationService notificationService =
                new NotificationService(new EmailSender());
        notificationService.send("Hello DIP!");
    }
}


// SRP — Single Responsibility Principle

class Order {
    private String productName;
    private int quantity;
    private double price;

    public Order(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}

class PriceCalculator {
    public double calculate(Order order) {
        return order.getQuantity() * order.getPrice() * 0.9;
    }
}

class PaymentService {
    public void processPayment(String paymentDetails) {
        System.out.println("Payment processed using: " + paymentDetails);
    }
}

class NotificationServiceSRP {
    public void send(String email) {
        System.out.println("Confirmation email sent to: " + email);
    }
}

// ==================================================
// OCP — Open Closed Principle
// ==================================================
interface SalaryCalculator {
    double calculate(double baseSalary);
}

class PermanentSalary implements SalaryCalculator {
    public double calculate(double baseSalary) {
        return baseSalary * 1.2;
    }
}

class ContractSalary implements SalaryCalculator {
    public double calculate(double baseSalary) {
        return baseSalary * 1.1;
    }
}

class InternSalary implements SalaryCalculator {
    public double calculate(double baseSalary) {
        return baseSalary * 0.8;
    }
}

class Employee {
    private String name;
    private double baseSalary;
    private SalaryCalculator salaryCalculator;

    public Employee(String name, double baseSalary, SalaryCalculator salaryCalculator) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.salaryCalculator = salaryCalculator;
    }

    public double calculateSalary() {
        return salaryCalculator.calculate(baseSalary);
    }
}

// ISP — Interface Segregation Principle

interface Printer {
    void print(String content);
}

interface Scanner {
    void scan(String content);
}

interface Fax {
    void fax(String content);
}

class AllInOnePrinter implements Printer, Scanner, Fax {
    public void print(String content) {
        System.out.println("Printing: " + content);
    }

    public void scan(String content) {
        System.out.println("Scanning: " + content);
    }

    public void fax(String content) {
        System.out.println("Faxing: " + content);
    }
}

class SimplePrinter implements Printer {
    public void print(String content) {
        System.out.println("Printing: " + content);
    }
}


// DIP — Dependency Inversion Principle

interface MessageSender {
    void sendMessage(String message);
}

class EmailSender implements MessageSender {
    public void sendMessage(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsSender implements MessageSender {
    public void sendMessage(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class NotificationService {
    private MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void send(String message) {
        sender.sendMessage(message);
    }
}
