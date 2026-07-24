package study;

import ch3.Calculator;

public class Person{
    public static void main(String[] args) {
        Calculator cal = new Calculator();
        int result = cal.add(20,50);
        System.out.println(" add result :" + result);
    }
}
