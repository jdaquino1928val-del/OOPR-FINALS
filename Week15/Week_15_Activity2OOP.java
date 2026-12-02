import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Week_15_Activity2_OOP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n==========================================");
            System.out.println("   WEEK 15 - ACTIVITY 2: OOP PROGRAMS");
            System.out.println("==========================================");
            System.out.println(" 1. Animal Sound Simulator (AnimalDemo)");
            System.out.println(" 2. Area Calculator (ShapeDemo)");
            System.out.println(" 3. Employee Pay Calculator (EmployeeDemo)");
            System.out.println(" 4. Delivery Fee Calculator (DeliveryDemo)");
            System.out.println(" 5. Student Grade Calculator (StudentDemo)");
            System.out.println(" 6. Vehicle Rental Billing System (RentalDemo)");
            System.out.println(" 7. Bank Account Withdrawal Simulator (BankDemo)");
            System.out.println(" 8. Library Late Fee System (LibraryDemo)");
            System.out.println(" 9. Online Store Checkout System (CheckoutDemo)");
            System.out.println("10. Campus Utility Billing System (UtilityBillingDemo)");
            System.out.println("11. Run ALL 10 Programs");
            System.out.println(" 0. Exit");
            System.out.print("Select a program (0-11): ");

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            int choice = scanner.nextInt();
            System.out.println();

            switch (choice) {
                case 1 -> AnimalDemo.main(new String[]{});
                case 2 -> ShapeDemo.main(new String[]{});
                case 3 -> EmployeeDemo.main(new String[]{});
                case 4 -> DeliveryDemo.main(new String[]{});
                case 5 -> StudentDemo.main(new String[]{});
                case 6 -> RentalDemo.main(new String[]{});
                case 7 -> BankDemo.main(new String[]{});
                case 8 -> LibraryDemo.main(new String[]{});
                case 9 -> CheckoutDemo.main(new String[]{});
                case 10 -> UtilityBillingDemo.main(new String[]{});
                case 11 -> {
                    AnimalDemo.main(new String[]{});
                    System.out.println();
                    ShapeDemo.main(new String[]{});
                    System.out.println();
                    EmployeeDemo.main(new String[]{});
                    System.out.println();
                    DeliveryDemo.main(new String[]{});
                    System.out.println();
                    StudentDemo.main(new String[]{});
                    System.out.println();
                    RentalDemo.main(new String[]{});
                    System.out.println();
                    BankDemo.main(new String[]{});
                    System.out.println();
                    LibraryDemo.main(new String[]{});
                    System.out.println();
                    CheckoutDemo.main(new String[]{});
                    System.out.println();
                    UtilityBillingDemo.main(new String[]{});
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Select between 0 and 11.");
            }
        }
    }
}

// ----------------------------------------------------------------------------
// Program 1: Animal Sound Simulator
// ----------------------------------------------------------------------------
abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

class AnimalDemo {
    public static void main(String[] args) {
        Animal bruno = new Dog("Bruno");
        Animal luna = new Cat("Luna");

        System.out.println(bruno.getName() + ": " + bruno.makeSound());
        System.out.println(luna.getName() + ": " + luna.makeSound());
    }
}

// ----------------------------------------------------------------------------
// Program 2: Area Calculator
// ----------------------------------------------------------------------------
abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5, 4);
        Shape circle = new Circle(3);

        Rectangle r = (Rectangle) rect;
        Circle c = (Circle) circle;

        System.out.printf("%s (%.0f x %.0f): %.2f%n",
                rect.getName(), r.getLength(), r.getWidth(), rect.calculateArea());
        System.out.printf("%s (radius %.0f): %.2f%n",
                circle.getName(), c.getRadius(), circle.calculateArea());
    }
}

// ----------------------------------------------------------------------------
// Program 3: Employee Pay Calculator
// ----------------------------------------------------------------------------
abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        Employee emp1 = new SalariedEmployee("E101", "Ana", 15000.00);
        Employee emp2 = new HourlyEmployee("E102", "Ben", 20, 200.00);

        System.out.printf("%s | %s | PHP %,.2f%n",
                emp1.getEmployeeId(), emp1.getName(), emp1.calculatePay());

        HourlyEmployee hourly = (HourlyEmployee) emp2;
        System.out.printf("%s | %s | PHP %,.2f (%.0f hours at PHP %.0f per hour)%n",
                emp2.getEmployeeId(), emp2.getName(), emp2.calculatePay(),
                hourly.getHoursWorked(), hourly.getHourlyRate());
    }
}

// ----------------------------------------------------------------------------
// Program 4: Delivery Fee Calculator
// ----------------------------------------------------------------------------
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public double getExpressSurcharge() {
        return expressSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
}

class DeliveryDemo {
    public static void main(String[] args) {
        Delivery d1 = new StandardDelivery("D101", 80.00);
        Delivery d2 = new ExpressDelivery("D102", 80.00, 50.00);

        System.out.printf("%s | Standard | PHP %.2f%n",
                d1.getTrackingNumber(), d1.calculateFee());

        ExpressDelivery exp = (ExpressDelivery) d2;
        System.out.printf("%s | Express | PHP %.2f (PHP %.0f base fee plus PHP %.0f surcharge)%n",
                d2.getTrackingNumber(), d2.calculateFee(),
                exp.getBaseFee(), exp.getExpressSurcharge());
    }
}

// ----------------------------------------------------------------------------
// Program 5: Student Grade Calculator
// ----------------------------------------------------------------------------
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = quizScore;
        this.examScore = examScore;
    }

    public double getQuizScore() {
        return quizScore;
    }

    public double getExamScore() {
        return examScore;
    }

    @Override
    public double calculateGrade() {
        return (quizScore * 0.40) + (examScore * 0.60);
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = activityScore;
        this.practicalScore = practicalScore;
    }

    public double getActivityScore() {
        return activityScore;
    }

    public double getPracticalScore() {
        return practicalScore;
    }

    @Override
    public double calculateGrade() {
        return (activityScore * 0.50) + (practicalScore * 0.50);
    }
}

class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new LectureStudent("S101", "Mia", 80, 90);
        Student s2 = new LabStudent("S102", "Leo", 85, 95);

        LectureStudent lec = (LectureStudent) s1;
        LabStudent lab = (LabStudent) s2;

        System.out.printf("%s | %s | %.2f (quiz %.0f, exam %.0f)%n",
                s1.getStudentId(), s1.getName(), s1.calculateGrade(),
                lec.getQuizScore(), lec.getExamScore());

        System.out.printf("%s | %s | %.2f (activity %.0f, practical %.0f)%n",
                s2.getStudentId(), s2.getName(), s2.calculateGrade(),
                lab.getActivityScore(), lab.getPracticalScore());
    }
}

// ----------------------------------------------------------------------------
// Program 6: Vehicle Rental Billing System
// ----------------------------------------------------------------------------
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental period must be at least 1 day.");
        }
        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private static final double DAILY_RATE = 1500.00;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return DAILY_RATE * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {
    private static final double DAILY_RATE = 600.00;
    private static final double DISCOUNT_RATE = 0.10;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        double total = DAILY_RATE * getRentalDays();
        if (getRentalDays() >= 3) {
            total *= (1.0 - DISCOUNT_RATE);
        }
        return total;
    }
}

class Van extends RentalVehicle {
    private static final double DAILY_RATE = 2000.00;
    private static final double CLEANING_FEE = 500.00;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public double calculateRentalCost() {
        return (DAILY_RATE * getRentalDays()) + CLEANING_FEE;
    }
}

class RentalDemo {
    public static void main(String[] args) {
        RentalVehicle[] fleet = {
            new Car("ABC-1234", 3),
            new Motorcycle("XYZ-5678", 3),
            new Van("VAN-9012", 3)
        };

        double combinedTotal = 0.0;
        System.out.print("Three days each: ");
        for (int i = 0; i < fleet.length; i++) {
            double cost = fleet[i].calculateRentalCost();
            combinedTotal += cost;
            System.out.printf("%s PHP %,.2f", fleet[i].getClass().getSimpleName(), cost);
            if (i < fleet.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.printf("%nCombined total: PHP %,.2f%n", combinedTotal);
    }
}

// ----------------------------------------------------------------------------
// Program 7: Bank Account Withdrawal Simulator
// ----------------------------------------------------------------------------
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    protected boolean debit(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private static final double MINIMUM_MAINTAINING_BALANCE = 500.00;

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (getBalance() - amount) < MINIMUM_MAINTAINING_BALANCE) {
            return false;
        }
        return debit(amount);
    }
}

class CheckingAccount extends BankAccount {
    private static final double TRANSACTION_FEE = 20.00;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        double totalDeduction = amount + TRANSACTION_FEE;
        return debit(totalDeduction);
    }
}

class BankDemo {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("SA-001", 1000.00),
            new CheckingAccount("CA-001", 1000.00)
        };

        for (BankAccount acc : accounts) {
            String label = acc instanceof SavingsAccount ? "Savings" : "Checking";

            boolean firstOk = acc.withdraw(400.00);
            double afterFirst = acc.getBalance();

            boolean secondOk = acc.withdraw(200.00);
            double afterSecond = acc.getBalance();

            System.out.printf("%s: PHP %,.2f after the first attempt%s | PHP %,.2f after the second%s%n",
                    label,
                    afterFirst, firstOk ? "" : " (rejected)",
                    afterSecond, secondOk ? "" : " (rejected)");
        }
    }
}

// ----------------------------------------------------------------------------
// Program 8: Library Late Fee System
// ----------------------------------------------------------------------------
abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private static final double RATE_PER_DAY = 5.00;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * RATE_PER_DAY;
    }
}

class Magazine extends LibraryItem {
    private static final double RATE_PER_DAY = 3.00;
    private static final double MAX_FEE = 30.00;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return Math.min(getDaysOverdue() * RATE_PER_DAY, MAX_FEE);
    }
}

class DVD extends LibraryItem {
    private static final double RATE_PER_DAY = 10.00;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * RATE_PER_DAY;
    }
}

class LibraryDemo {
    public static void main(String[] args) {
        List<LibraryItem> items = new ArrayList<>();
        items.add(new Book("B01", "Clean Code", 4));
        items.add(new Magazine("M01", "Tech Monthly", 12));
        items.add(new DVD("D01", "Inception", 0));

        double totalFees = 0.0;
        int itemsWithFee = 0;

        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            double fee = item.calculateLateFee();
            totalFees += fee;
            if (fee > 0) {
                itemsWithFee++;
            }

            System.out.printf("%s (%d days): PHP %.2f",
                    item.getClass().getSimpleName(), item.getDaysOverdue(), fee);
            if (i < items.size() - 1) {
                System.out.print(" | ");
            }
        }
        System.out.printf("%nTotal: PHP %.2f across %d items%n", totalFees, itemsWithFee);
    }
}

// ----------------------------------------------------------------------------
// Program 9: Online Store Checkout System
// ----------------------------------------------------------------------------
abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100.");
        }
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (1.0 - (discountPercent / 100.0));
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int qty = getQuantity();
        int completeGroupsOfThree = qty / 3;
        int remainingUnits = qty % 3;
        int payableUnits = (completeGroupsOfThree * 2) + remainingUnits;
        return payableUnits * getUnitPrice();
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        List<Product> cart = new ArrayList<>();
        cart.add(new RegularProduct("Regular", 100.00, 2));
        cart.add(new DiscountedProduct("Discounted", 200.00, 3, 10));
        cart.add(new BundleProduct("Bundle", 50.00, 7));

        double grandTotal = 0.0;
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            double subtotal = p.calculateSubtotal();
            grandTotal += subtotal;

            if (p instanceof DiscountedProduct dp) {
                System.out.printf("%s (%d x PHP %.0f, %.0f%% off): PHP %.2f",
                        p.getName(), p.getQuantity(), p.getUnitPrice(),
                        dp.getDiscountPercent(), subtotal);
            } else {
                System.out.printf("%s (%d x PHP %.0f): PHP %.2f",
                        p.getName(), p.getQuantity(), p.getUnitPrice(), subtotal);
            }

            if (i < cart.size() - 1) {
                System.out.print(" | ");
            }
        }
        System.out.printf(" | Grand total: PHP %.2f%n", grandTotal);
    }
}

// ----------------------------------------------------------------------------
// Program 10: Campus Utility Billing System
// ----------------------------------------------------------------------------
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kwhUsed;

    public ElectricityAccount(String accountNumber, String accountHolder, double kwhUsed) {
        super(accountNumber, accountHolder);
        if (kwhUsed < 0) {
            throw new IllegalArgumentException("Electricity usage cannot be negative.");
        }
        this.kwhUsed = kwhUsed;
    }

    public double getKwhUsed() {
        return kwhUsed;
    }

    @Override
    public double calculateBill() {
        if (kwhUsed <= 100) {
            return kwhUsed * 10.0;
        }
        return (100 * 10.0) + ((kwhUsed - 100) * 15.0);
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMetersUsed;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMetersUsed) {
        super(accountNumber, accountHolder);
        if (cubicMetersUsed < 0) {
            throw new IllegalArgumentException("Water usage cannot be negative.");
        }
        this.cubicMetersUsed = cubicMetersUsed;
    }

    public double getCubicMetersUsed() {
        return cubicMetersUsed;
    }

    @Override
    public double calculateBill() {
        if (cubicMetersUsed <= 10) {
            return cubicMetersUsed * 20.0;
        }
        return (10 * 20.0) + ((cubicMetersUsed - 10) * 35.0);
    }
}

class InternetAccount extends UtilityAccount {
    private double gbUsed;

    public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
        super(accountNumber, accountHolder);
        if (gbUsed < 0) {
            throw new IllegalArgumentException("Internet usage cannot be negative.");
        }
        this.gbUsed = gbUsed;
    }

    public double getGbUsed() {
        return gbUsed;
    }

    @Override
    public double calculateBill() {
        double baseFee = 999.0;
        if (gbUsed <= 100) {
            return baseFee;
        }
        return baseFee + ((gbUsed - 100) * 10.0);
    }
}

class UtilityBillingDemo {
    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("EL-01", "Main Campus", 120),
            new WaterAccount("WA-01", "Main Campus", 15),
            new InternetAccount("IN-01", "Main Campus", 120)
        };

        UtilityAccount highestAccount = accounts[0];
        double highestBill = accounts[0].calculateBill();

        for (int i = 0; i < accounts.length; i++) {
            UtilityAccount acc = accounts[i];
            double bill = acc.calculateBill();

            if (bill > highestBill) {
                highestBill = bill;
                highestAccount = acc;
            }

            if (acc instanceof ElectricityAccount e) {
                System.out.printf("Electricity (%.0f kWh): PHP %,.2f", e.getKwhUsed(), bill);
            } else if (acc instanceof WaterAccount w) {
                System.out.printf("Water (%.0f m³): PHP %,.2f", w.getCubicMetersUsed(), bill);
            } else if (acc instanceof InternetAccount net) {
                System.out.printf("Internet (%.0f GB): PHP %,.2f", net.getGbUsed(), bill);
            }

            if (i < accounts.length - 1) {
                System.out.print(" | ");
            }
        }

        String highestType = highestAccount.getClass().getSimpleName().replace("Account", "");
        System.out.printf(" | Highest bill: %s, PHP %,.2f%n", highestType, highestBill);
    }
}