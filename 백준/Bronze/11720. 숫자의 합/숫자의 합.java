import java.util.Scanner;
import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] numsInt = new int[N];
        
        // String 문자열 받기
        String nums = sc.next();
        // String 배열에 한글자씩 넣기
        String[] numsString = nums.split("");
        // String배열을 다시 int배열에 넣기
        for (int i=0; i< numsString.length; i++){
            numsInt[i] = parseInt(numsString[i]);
        }

        // 합산
        int sum = 0;
        for (int i=0; i<N; i++){
            sum += numsInt[i];
        }

        // 출력
        System.out.println(sum);

    }
}