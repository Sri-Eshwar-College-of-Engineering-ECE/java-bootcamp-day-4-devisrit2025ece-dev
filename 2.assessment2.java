// 1. Student Class
class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Raj", 101);
        Student s2 = new Student("Priya", 102);

        s1.display();
        s2.display();
    }
}

// 2. Employee Class
class Employee {
    String employeeName;
    static int count = 0; // static variable

    Employee(String employeeName) {
        this.employeeName = employeeName;
        count++; // increment whenever object is created
    }

    void display() {
        System.out.println("Employee Name: " + employeeName);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Arun");
        Employee e2 = new Employee("Meena");

        e1.display();
        e2.display();

        System.out.println("Total Employees: " + Employee.count);
    }
}

// 3. Car Class
class Car {
    String brand;
    int price;
    static String company = "ABC Motors"; // static variable

    Car(String brand, int price) {
        this.brand = brand;
        this.price = price;
    }

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Car c1 = new Car("Sedan", 500000);
        Car c2 = new Car("SUV", 800000);
        Car c3 = new Car("Hatchback", 300000);

        c1.display();
        c2.display();
        c3.display();
    }
}

// 4. BankAccount Class
class BankAccount {
    int accountNumber;
    double balance;
    static String bankName = "State Bank"; // static variable

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Bank: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(1001, 15000);
        BankAccount b2 = new BankAccount(1002, 25000);

        b1.display();
        b2.display();
    }
}

// 5. Product Class
class Product {
    int productId;
    String productName;
    static int totalProducts = 0; // static variable

    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
        totalProducts++; // increment whenever object is created
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
    }

    public static void main(String[] args) {
        Product p1 = new Product(1, "Laptop");
        Product p2 = new Product(2, "Mobile");
        Product p3 = new Product(3, "Tablet");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Total Products Created: " + Product.totalProducts);
    }
}
