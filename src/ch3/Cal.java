package ch3;

import java.util.Scanner;

public class Cal {
    public static void main(String[] args) {
        int num1, num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("첫번째 숫자를 입력하세요: ");
        num1 = sc.nextInt();
        System.out.println("1번: 입력된 숫자 = " + num1);

        System.out.println("두번째 숫자를 입력하세요 : ");
        num2 = sc.nextInt();
        System.out.println("2번: 입력된 숫자 = " + num2);

        System.out.printf("%d + %d", num1, num2);
        System.out.print(num1 +num2);



        sc.close();
    }
}
