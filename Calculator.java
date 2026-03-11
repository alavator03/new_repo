package ru.yandex.calculator;

public class Calculator {
    public static void main(String[] args) {
        System.out.println("Калькулятор запущен");
        nonExistentMethod(); // Этой методы не существует!
    }
    
    public static int add(int a, int b) {
        return a + b;
    }
}
EOF


package ru.yandex.calculator;

public class Calculator {
    public static void main(String[] args) {
        System.out.println("Калькулятор запущен");
    }
    
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static int multiply(int a, int b) {
        return a * b;
    }
}
EOF