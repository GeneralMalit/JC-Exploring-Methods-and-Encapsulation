package org.example;


public class LabSolution {

    public static void main(String[] args) {
        System.out.println("--- Exercise 1: Designing Methods ---");
        Car myCar = new Car();
        myCar.startEngine();
        String status = myCar.drive(60);
        System.out.println(status);
        myCar.turnOffEngine();
        System.out.println();

        System.out.println("--- Exercise 2: Passing Parameters: Primitives vs. Objects ---");
        int originalValue = 50;
        System.out.println("Before method call: " + originalValue);
        ParameterPassing.modifyValue(originalValue);
        System.out.println("After method call: " + originalValue);
        System.out.println();

        Student student = new Student("Alex");
        System.out.println("Name before change: " + student.getName());
        StudentChallenge.changeStudentName(student, "Jordan");
        System.out.println("Name after change: " + student.getName());
        System.out.println();

        System.out.println("--- Exercise 3: Using Varargs ---");
        VarargsExample.printMessages("Hello", "World");
        VarargsExample.printMessages("Testing", "Varargs", "Here");
        VarargsExample.printMessages();
        System.out.println();

        System.out.println("Largest in (10, 5, 25, 15) is: " + VarargsChallenge.findLargest(10, 5, 25, 15));
        System.out.println("Largest in (-5, -1, -10) is: " + VarargsChallenge.findLargest(-5, -1, -10));
        System.out.println("Largest with no numbers is: " + VarargsChallenge.findLargest());
        System.out.println();

        System.out.println("--- Exercise 4: Access Specifiers ---");
        Bank bank = new Bank();
        Bank.run();

        SmartDoor door = new SmartDoor();
        System.out.println("Is the door locked? " + door.isLocked());
        System.out.println("Locking the door...");
        door.lockDoor();
        System.out.println("Is the door locked? " + door.isLocked());
        System.out.println("Unlocking the door...");
        door.unlockDoor();
        System.out.println("Is the door locked? " + door.isLocked());
        System.out.println();

        System.out.println("--- Exercise 5: Static Methods and Variables ---");
        System.out.println("App Name: " + Utility.getAppName());
        Utility utilInstance = new Utility();
        System.out.println("Instance ID: " + utilInstance.getInstanceId());
        System.out.println();

        double celsiusTemp = 25.0;
        System.out.println(celsiusTemp + " degrees C is " + Converter.celsiusToFahrenheit(celsiusTemp) + " degrees F.");
        System.out.println();

        System.out.println("--- Exercise 6: Method Overloading ---");
        Display d = new Display();
        d.show(42);
        d.show("Hello");
        d.show("Goodbye", 3);
        System.out.println();

        double fahrenheitTemp = 77.0;
        System.out.println(fahrenheitTemp + " degrees F is " + Converter.fahrenheitToCelsius(fahrenheitTemp) + " degrees C.");
        System.out.println();

        System.out.println("--- Exercise 7: Constructors and Constructor Overloading ---");
        Pizza pizza1 = new Pizza();
        pizza1.display();

        Pizza pizza2 = new Pizza("Pepperoni");
        pizza2.display();

        Pizza pizza3 = new Pizza("Mushroom and Onion", 16);
        pizza3.display();
        System.out.println();

        Computer comp1 = new Computer();
        System.out.println("Computer 1: Brand = " + comp1.getBrand() + ", RAM = " + comp1.getRamInGB() + "GB");

        Computer comp2 = new Computer("Dell");
        System.out.println("Computer 2: Brand = " + comp2.getBrand() + ", RAM = " + comp2.getRamInGB() + "GB");

        Computer comp3 = new Computer("Apple", 16);
        System.out.println("Computer 3: Brand = " + comp3.getBrand() + ", RAM = " + comp3.getRamInGB() + "GB");
        System.out.println();

        System.out.println("--- Exercise 8: Encapsulation ---");
        Thermostat stat = new Thermostat(22.5);
        System.out.println("Initial temp: " + stat.getTemperatureCelsius());

        stat.setTemperatureCelsius(5.0);
        System.out.println("Temp after invalid change: " + stat.getTemperatureCelsius());

        stat.setTemperatureCelsius(25.0);
        System.out.println("Temp after valid change: " + stat.getTemperatureCelsius());
        System.out.println();

        User user = new User("initial_password");
        System.out.println("Current masked password: " + user.getPassword());

        System.out.println("Attempting to set short password 'pass'...");
        user.setPassword("pass");
        System.out.println("Current masked password: " + user.getPassword());

        System.out.println("Attempting to set valid password 'secure_password_123'...");
        user.setPassword("secure_password_123");
        System.out.println("Current masked password: " + user.getPassword());
        System.out.println();
    }
}

class Car {
    public void startEngine() {
        System.out.println("Engine has started.");
    }

    public String drive(int speed) {
        return "The car is moving at " + speed + " mph.";
    }

    public void turnOffEngine() {
        System.out.println("Engine has been turned off.");
    }
}

class ParameterPassing {
    public static void modifyValue(int value) {
        value = 100;
        System.out.println("Inside method: " + value);
    }
}

class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class StudentChallenge {
    public static void changeStudentName(Student student, String newName) {
        student.setName(newName);
    }
}

class VarargsExample {
    public static void printMessages(String... messages) {
        System.out.println("Number of messages: " + messages.length);
        for (String msg : messages) {
            System.out.print(msg + " ");
        }
        System.out.println();
    }
}

class VarargsChallenge {
    public static int findLargest(int... numbers) {
        if (numbers.length == 0) {
            return Integer.MIN_VALUE; //min value is the
        }
        int largest = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        return largest;
    }
}


class SmartDoor {
    private boolean isLocked = false;

    public void lockDoor() {
        this.isLocked = true;
    }

    public void unlockDoor() {
        this.isLocked = false;
    }

    public boolean isLocked() {
        return isLocked;
    }
}

class Utility {
    public static String getAppName() {
        return "My Awesome App";
    }

    public String getInstanceId() {
        return "ID-12345";
    }
}

class Converter {
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}

class Display {
    public void show(String message) {
        System.out.println("Message: " + message);
    }

    public void show(String message, int times) {
        System.out.println("Repeating Message:");
        for (int i = 0; i < times; i++) {
            System.out.println(message);
        }
    }

    public void show(int number) {
        System.out.println("Number: " + number);
    }
}

class Pizza {
    private String toppings;
    private int size;

    public Pizza() {
        this.toppings = "Cheese";
        this.size = 12;
        System.out.println("Default pizza created.");
    }

    public Pizza(String toppings) {
        this();
        this.toppings = toppings;
        System.out.println("Pizza with custom toppings created.");
    }

    public Pizza(String toppings, int size) {
        this.toppings = toppings;
        this.size = size;
        System.out.println("Fully custom pizza created.");
    }

    public void display() {
        System.out.println("Size: " + size + " inches, Toppings: " + toppings);
    }
}

class Computer {
    private String brand;
    private int ramInGB;

    public Computer() {
        this("Generic", 8);
    }

    public Computer(String brand) {
        this(brand, 8);
    }

    public Computer(String brand, int ramInGB) {
        this.brand = brand;
        this.ramInGB = ramInGB;
    }

    public String getBrand() {
        return brand;
    }

    public int getRamInGB() {
        return ramInGB;
    }
}

class Thermostat {
    private double temperatureCelsius;

    public Thermostat(double temp) {
        setTemperatureCelsius(temp);
    }

    public double getTemperatureCelsius() {
        return this.temperatureCelsius;
    }

    public void setTemperatureCelsius(double temp) {
        if (temp >= 10.0 && temp <= 30.0) {
            this.temperatureCelsius = temp;
        } else {
            System.out.println("Error: Temperature must be between 10.0 and 30.0 Celsius.");
        }
    }
}

class User {
    private String password;

    public User(String password) {
        setPassword(password);
    }

    public String getPassword() {
        return "*".repeat(password.length());
    }

    public void setPassword(String password) {
        if (password.length() >= 8) {
            this.password = password;
        } else {
            System.out.println("Error: Password must be at least 8 characters long.");
        }
    }
}