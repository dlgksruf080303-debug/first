import com.sun.tools.attach.AgentInitializationException;

public class IfTest {
    public static void main(String[] args) {
        int age = 20;

        System.out.println("당신의 나이는" + age + "살 입니다.");

    if (age <= 19) {
        System.out.println("할인대상입니다.");
    } else if (age >= 60) {
        System.out.println("할인대상입니다.");
    } else {
        System.out.println("할인 대상이 아닙니다.");
    }


    }
}
