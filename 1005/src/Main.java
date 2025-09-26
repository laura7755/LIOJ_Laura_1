import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    // 計算 n 的「真因數和」（不含 n 本身）
    static long sumProperDivisors(long n) {
        if (n <= 1) return 0;
        long sum = 1;                   // 1 一定是除數（n>1）
        long sqrt = (long)Math.sqrt(n);
        for (long i = 2; i <= sqrt; i++) {
            if (n % i == 0) {
                long j = n / i;
                sum += i;
                if (j != i) sum += j;   // 避免平方根重複加
            }
        }
        return sum;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;       // 忽略空行

            int n;
            try {
                n = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                continue;                       // 非數字行直接跳過
            }

            if (n == 0) break;                  // 結束條件
            if (n < 2) {                        // 題目定義外的保護
                out.append("QQ\n");
                continue;
            }

            long m = sumProperDivisors(n);      // 假設的「伴侶」
            if (m != n && m > 0 && sumProperDivisors(m) == n) {
                out.append(m).append('\n');
            } else {
                out.append("QQ").append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
