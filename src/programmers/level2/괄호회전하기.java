package programmers.level2;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class 괄호회전하기 {
    public static class MySolution {
        public int solution(String s) {
            int answer = 0;
            char[] cArr = s.toCharArray();
            // 리스트로 옮김
            List<Character> strings = new ArrayList<>();
            for (int i = 0; i < s.length(); i++) {
                strings.add(cArr[i]);
            }
            // 매 회전마다 검사
            for (int i = 0; i < s.length(); i++) {
                Deque<Character> stack = new ArrayDeque<>();
                for (int j = 0; j < strings.size(); j++) {
                    char c = strings.get(j);
                    if (!stack.isEmpty()) {
                        char prevC = stack.peek();
                        if ((prevC == '{' && c == '}')
                                || (prevC == '(' && c == ')')
                                || (prevC == '[' && c == ']')) {
                            stack.pop(); // 맨 위와 짝이 맞으면 둘 다 제거
                            continue;
                        }
                    }
                    stack.push(c); // 짝이 아니면 쌓음
                }
                if (stack.isEmpty()) answer++; // 다 지워지면 올바른 괄호
                strings.add(strings.get(0)); // 맨 앞을 뒤에 붙이고
                strings.remove(0); // 앞을 지움 = 왼쪽으로 1칸 회전
            }
            return answer;
        }
    }

    // 실제로 회전해 리스트 복사, remove(0)(이후 리스트 안 전체 요소 이동) 시간 소요

    public static class OptimalSolution {
        public int solution(String s) {
            int n = s.length();
            if (n % 2 != 0) return 0; // 홀수 길이는 짝이 맞지 않음
            int count = 0;
            for (int x = 0; x < n; x++) {
                if (isValid(s, x)) count++; // x칸 회전한 문자열이 올바르면 count++
            }
            return count;
        }

        private boolean isValid(String s, int x) {
            int n = s.length();
            Deque<Character> stack = new ArrayDeque<>();
            for (int j = 0; j < n; j++) {
                char c = s.charAt((x + j) % n); // 실제로 돌리지 않고 인덱스만 돌림
                if (c == '(' || c == '[' || c == '{') {
                    stack.push(c); // 여는 괄호는 쌓음
                } else {
                    if (stack.isEmpty()) return false;
                    char open = stack.pop();
                    if ((c == ')' && open != '(') ||
                            (c == ']' && open != '[') ||
                            (c == '}' && open != '{')
                    ) return false; // 닫는 괄호인데 짝이 없음 -> 더 볼 필요 없이 실패
                }
            }
            return stack.isEmpty(); // 열린 채 남은 게 없어야 valid
        }
    }
}
