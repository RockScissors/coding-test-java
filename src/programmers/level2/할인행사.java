package programmers.level2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class 할인행사 {
    public static class MySolution {
        public int solution(String[] want, int[] number, String[] discount) {
            int answer = 0;
            Map<String, Integer> map = new HashMap<>();
            for (int i = 0; i < want.length; i++) {
                map.put(want[i], number[i]);
            }
            for (int i = 0; i < 10; i++) {
                map.merge(discount[i], -1, (a, b) -> a - 1);
            }
            if (isEmpty(map)) answer++;
            for (int i = 10; i < discount.length; i++) {
                map.merge(discount[i - 10], 1, Integer::sum);
                map.merge(discount[i], -1, (a, b) -> a - 1);
                if (isEmpty(map)) answer++;
            }
            return answer;
        }

        private boolean isEmpty(Map<String, Integer> map) {
            for (String k : (Set<String>) map.keySet()) {
                if (map.get(k) > 0) return false;
            }
            return true;
        }
    }
}
