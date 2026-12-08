import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();

        // List에 중복된 숫자 없이 숫자 넣기
        for (int i=0; i<N; i++){
            int number = sc.nextInt();
            boolean check = false;
            for (int checkNum : nums){
                if (checkNum == number){
                    check = true;
                    break;
                }
            }
            if (check == false){
                nums.add(number);
            }
            check = true;
        }

        // 오름차순 정렬하기
        nums.sort(null);

        // 출력
        for (int i=0; i<nums.size(); i++){
            System.out.println(nums.get(i));
        }

    }
}