package programmers.level2;

import java.util.Arrays;

public class N개의최소공배수 {
    public static class MySolution {
        public int solution(int[] arr) {
            Arrays.sort(arr);

            int lcm = 1;
            int max = arr[arr.length - 1];
            for (int i = 2; i <= max;) {
                boolean exist = false;
                for (int j = 0; j < arr.length; j++) {
                    if (arr[j] % i == 0) {
                        arr[j] /= i;
                        exist = true;
                    }
                }
                if (exist) lcm *= i;
                else i++;
            }
            return lcm;
        }
    }

    public static class OptimalSolution {
        public int solution(int[] arr) {
            int lcm = arr[0];
            for (int i = 1; i < arr.length; i++) {
                int cur = lcm;
                // lcm의 배수를 하나씩 올려가며 arr[i]로 나눠지는 첫 수를 찾는다
                while (cur % arr[i] != 0) cur += lcm;
                lcm = cur;
            }
             return lcm;
        }
    }
}
