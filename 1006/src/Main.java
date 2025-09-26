import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;

        // 讀 N
        int N = readIntSkippingBlanks(br);
        if (N <= 0) return; // 保護

        // 讀 M 與 M 個被占座位
        int M = readIntSkippingBlanks(br);
        boolean[] used = new boolean[N + 1]; // 1..N
        for (int i = 0; i < M; i++) {
            int a = readIntSkippingBlanks(br);
            if (a >= 1 && a <= N) used[a] = true;
        }

        int cols = N / 2;
        int ans = 0;

        // 垂直同欄 (odd, even)
        for (int c = 0; c < cols; c++) {
            int top = 2 * c + 1;
            int bot = top + 1;
            if (!used[top] && !used[bot]) ans++;
        }

        // 上排水平 (odd, odd)
        for (int c = 0; c < cols - 1; c++) {
            int leftTop = 2 * c + 1;
            int rightTop = leftTop + 2;
            if (!used[leftTop] && !used[rightTop]) ans++;
        }

        // 下排水平 (even, even)
        for (int c = 0; c < cols - 1; c++) {
            int leftBot = 2 * c + 2;
            int rightBot = leftBot + 2;
            if (!used[leftBot] && !used[rightBot]) ans++;
        }

        System.out.println(ans);
    }

    // 讀取下一個非空白行的整數
    private static int readIntSkippingBlanks(BufferedReader br) throws IOException {
        String s;
        while ((s = br.readLine()) != null) {
            s = s.trim();
            if (!s.isEmpty()) return Integer.parseInt(s);
        }
        return -1;
    }
}
