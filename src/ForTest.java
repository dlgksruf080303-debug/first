import java.util.zip.Checksum;

public class ForTest {
    public static void main(String[] args) {
        int sum =0 , num , checkNum = 0;

        for (num = 1; num <= 5 ; num++ ){
            sum = sum + num ;
        }

        System.out.println("sum 은 " + sum);

        if (checkNum >10){
            System.out.println("정상");
        }
    }
}
