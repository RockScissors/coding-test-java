package programmers.level2;

public class 이진변환반복하기 {
    public static class MySolution {
        public int[] solution(String s) {
            int count = 0;
            int zeroCount = 0;

            while (!s.equals("1")) {
                int oneCount = 0;
                for (int i = 0; i < s.length(); i++) {
                    if (s.charAt(i) == '1') oneCount++;
                }
                zeroCount += s.length() - oneCount;
                s = toBinary(oneCount);
                count++;
            }
            return new int[]{count, zeroCount};
        }

        // 이진수 String으로 변환
        private String toBinary(int i) {
            StringBuilder sb = new StringBuilder();
            while (i > 0) {
                sb.append(i % 2);
                i /= 2;
            }
            return sb.reverse().toString();
        }
    }

    // Integer.toBinaryString(n) : 10진수 -> 2진수 문자열
    // Integer.parseInt("1010", 2) : 2진수 문자열 -> 10진수
    // Integer.toString(n, 3) : 원하는 진법으로 변환

    public static class OptimalSolution {
        public int[] solution(String s) {
            int count = 0;
            int zeros = 0;
            while (!s.equals("1")) {
                // 0을 지운 길이 = 1의 개수
                int ones = s.replace("0", "").length();
                zeros += s.length() - ones;
                s = Integer.toBinaryString(ones);
                count++;
            }
            return new int[]{count, zeros};
        }
    }
}
