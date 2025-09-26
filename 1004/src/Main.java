import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String first;
        // 讀掉前面的空行
        while ((first = br.readLine()) != null && first.trim().isEmpty()) {}
        if (first == null) return;

        int M = Integer.parseInt(first.trim());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < M; i++) {
            String line;
            // 允許中間有空行
            while ((line = br.readLine()) != null && line.trim().isEmpty()) {}
            if (line == null) break;

            StringTokenizer st = new StringTokenizer(line);
            String aStr = st.nextToken();
            String bStr = st.nextToken();
            int k = Integer.parseInt(st.nextToken()); // 1: 大者勝, -1: 小者勝

            BigInteger A = new BigInteger(aStr);
            BigInteger B = new BigInteger(bStr);

            int cmp = A.compareTo(B);
            String ans;
            if (cmp == 0) {
                ans = "DRAW";
            } else {
                boolean aWins = (k == 1 && cmp > 0) || (k == -1 && cmp < 0);
                ans = aWins ? "A" : "B";
            }
            sb.append(ans);
            if (i != M - 1) sb.append('\n');
        }
        System.out.print(sb.toString());
    }
}
