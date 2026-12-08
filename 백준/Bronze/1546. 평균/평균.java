import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        double[] scores = new double[N];
        double maxScore = 0.0;

        // 점수 입력하고 최고점수 찾기
        for (int i=0; i<N; i++){
            scores[i] = (double)sc.nextInt();
            if (scores[i] > maxScore){
                maxScore = scores[i];
            }
        }

        // 점수 바꾸기
        for (int i=0; i<N; i++){
            scores[i] = scores[i]/maxScore*100;
        }

        // 새로운 평균 출력
        double sum = 0;
        for (int i=0; i<N; i++){
            sum += scores[i];
        }
        double avg = sum/N;

        System.out.println(avg);
    }
}