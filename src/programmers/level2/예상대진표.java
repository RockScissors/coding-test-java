package programmers.level2;

public class 예상대진표 {
    public static class MySolution {
        public int solution(int n, int a, int b) {
            int num = n;
            int count = 0;
            while (num > 1) {
                num /= 2;
                count++;
            }

            // 참가자를 0 ~ n-1번으로 일렬로 세우고
            // 전체 n을 반으로 가르는 half 선을 그음
            // a, b가 선의 양쪽에 있으면 결승 (마지막 라운드)에서 만남
            // 같은 쪽에 있으면 그 반을 다시 가르는 선을 그음
            // 갈라지면 결승 바로 전 라운드에서 만남. 같은 쪽이면 다시 반으로 가르고 이후 반복

            // count : 현재 보는 범위에서의 마지막으로 열리는 라운드 번호
            // half : 현재 범위를 반으로 가르는 선의 위치
            // len : 다음 단계에서 선을 옮길 거리
            a -= 1; b -= 1; // 인덱스 0부터 시작하도록 조정
            int half = n / 2;
            int len = half;
            while (count > 0) {
                if ((a < half && b >= half) || (b < half && a >= half)) return count;
                len /= 2;
                if (a >= half && b >= half) half += len;
                else if (a < half && b < half) half -= len;
                count--;
            }
            return count;
        }
    }

    public static class OptimalSolution {
        public int solution(int n, int a, int b) {
            // 한 라운드가 끝나면 이긴 사람은 새 번호를 받음
            // 1 2 3 4 5 6 7 8
            // 1 1 2 2 3 3 4 4
            // 새 번호 = (번호 + 1) / 2

            // a와 b가 같은 경기에 배정되어 있으면 이후의 새 번호가 같아짐
            // 두 번호가 같아지는 순간의 라운드 수가 답
            int answer = 0;
            while (a != b) { // 번호가 같아지면 = 방금 라운드에서 만난 것
                a = (a + 1) / 2;
                b = (b + 1) / 2;
                answer++;
            }
            return answer;
        }
    }
}
