import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();              // 字串數量
        StringBuilder S = new StringBuilder();
        for (int i = 0; i < n; i++) {
            S.append(sc.next());           // 逐行接到大字串 S
        }

        int m = sc.nextInt();              // 需要查的索引數量
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < m; i++) {
            int idx = sc.nextInt();        // 1-based
            ans.append(S.charAt(idx - 1)); // 轉成 0-based 取字元
        }

        System.out.print(ans.toString());  // 輸出結果
        sc.close();
    }

}
