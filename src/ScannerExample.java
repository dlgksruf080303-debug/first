import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("나이를 입력하세요: ");
        int age = sc.nextInt();

        System.out.print("키를 입력하세요: ");
        double height = sc.nextDouble();

        System.out.print("이름을 입력하세요: ");
        String name = sc.next();

        sc.nextLine();

        System.out.print("주소를 입력하세요: ");
        String address = sc.nextLine();

        System.out.println();
        System.out.println("===== 입력 결과 =====");
        System.out.println("나이: " + age);
        System.out.println("키: " + height);
        System.out.println("이름: " + name);
        System.out.println("주소: " + address);

        sc.close();
    }
}
