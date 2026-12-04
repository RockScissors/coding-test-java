package programmers.level1;

import java.util.Arrays;

public class 과일장수 {
    public static class MySolution {
        public int solution(int k, int m, int[] score) {
            int result = 0;
            // 작은 애들은 작은 애들끼리 묶어야 됨
            // 정렬 후 내림차순으로 n개씩 묶고 남는 건 버림
            // 한 번 쭉 훑으며 최솟값 꺼내고 최솟값*개수 더하기
            // 인덱스를 벗어나면 개수만큼 안 남았다는 의미니까 걍 버리고 break;
            Arrays.sort(score);
            int idx = score.length - m; // 묶음 중 가장 작은 것의 인덱스
            while (idx >= 0) {
                result += score[idx] * m;
                idx -= m;
            }
            return result;
        }
    }
}
