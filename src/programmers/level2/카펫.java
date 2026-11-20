package programmers.level2;

public class 카펫 {
    public static class MySolution {
        public int[] solution(int brown, int yellow) {
            int rectHalfLen = (brown + 4) / 2;
            int width = 0; int height = 0;
            for (int i = 3; i <= rectHalfLen / 2; i++) {
                if (i * (rectHalfLen - i) == brown + yellow) {
                    width = rectHalfLen - i;
                    height = i;
                    break;
                }
            }
            return new int[]{width, height};
        }
    }
}
