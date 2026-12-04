package programmers.level1;

public class _3진법뒤집기 {
    public static class MySolution {
        public int solution(int n) {
            int answer = 0;

            // 뒤집힌 3진법 string으로
            StringBuilder reverseThreeBase = new StringBuilder();
            while (n > 0) {
                reverseThreeBase.append(n % 3);
                n /= 3;
            }
            // 10진법 int로
            int digit = 1;
            for (int i = reverseThreeBase.length() - 1; i >= 0; i--) {
                answer += Integer.valueOf(reverseThreeBase.charAt(i) - '0') * digit;
                digit *= 3;
            }

            return answer;
        }
    }

    // StringBuilder.insert(index, num) -> index번 자리에 num을 끼워넣기

    public static class OptimalSolution {
        public int solution(int n) {
            int answer = 0;
            while (n > 0) {
                // n % 3  : n을 3진법으로 썼을 때 맨 끝자리 숫자
                // answer * 3 : 지금까지 쌓은 숫자들을 한 자리씩 왼쪽으로 밀기
                // + n % 3    : 방금 뽑은 숫자를 맨 오른쪽 자리에 붙이기
                answer = answer * 3 + n % 3;
                n /= 3; // 맨 끝자리를 버리고 다음 자리로
            }
            return answer;
        }
    }
}
