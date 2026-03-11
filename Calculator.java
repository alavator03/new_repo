package ru.yandex.calculator;

public class Calculator {
    public static void main(String[] args) {
        System.out.println("Калькулятор запущен");
    }
    
    // Оставляем оба метода: и старый add с двумя параметрами, и новый с тремя
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public static int multiply(int a, int b) {
        return a * b;
    }
}
EOF