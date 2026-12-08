import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] nums = new int[N];

        // 배열에 숫자 넣기
        for (int i=0; i<N; i++){
            nums[i] = sc.nextInt();
        }

        // 정렬
        Arrays.sort(nums);

        // 출력
        for (int i=0; i<N; i++){
            System.out.println(nums[i]);
        }

    }
}