package programmers.level2;

import java.util.Arrays;
import java.util.Comparator;

public class HIndex {
    public static class MySolution {
        public int solution(int[] citations) {
            Integer[] c = new Integer[citations.length];
            for (int i = 0; i < citations.length; i++) {
                c[i] = citations[i];
            }
            Arrays.sort(c, Comparator.reverseOrder());

            int h = 0;
            for (int i = 0; i < c.length; i++) {
                if (c[i] < i + 1) break;
                h = i + 1;
            }
            return h;
        }
    }

    // 프리미티브 타입 배열은 Arrays.sort()에 Comparator 넘기기 불가
    // 넘기지 않는 sort는 가능 Arrays.sort(intArr)

    // Integer[] -> int[] : Arrays.stream(IntegerArr).mapToInt(Integer::intValue).toArray();

    // int[] -> Integer[] : Arrays.stream(intArr).boxed().toArray(Integer[]::new);
    // boxed() 단계에서는 Stream<Integer>

    // Comparator.naturalOrder() 오름차순 (ex. Arrays.sort(arr, Comparator.naturalOrder())
    // Comparator.reverseOrder() 내림차순
    // Arrays.sort(arr, (a,b) -> Integer.compare(a,b)) 오름차순
    // Arrays.sort(arr, (b,a) -> Integer.compare(b,a)) 내림차순

    public static class OptimalSolution {
        public int solution(int[] citations) {
            Arrays.sort(citations);
            for (int i = 0; i < citations.length; i++) {
                int h = citations.length - i;
                if (citations[i] >= h) return h;
            }
            return 0;
        }
    }
}
