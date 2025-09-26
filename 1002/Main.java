//public class Main {
//    public static void main(String[] args){
//        System.out.println("Hello World");
////        char myVar1=65, myVar2=3;
////        System.out.println("myVar1 = " + myVar1);
////        System.out.println(integer.MAX_VALUE);
//        System.out.println((1L << 31)-1);
//        System.out.println((int) Math.pow(2,31)-1);
//    }
//
//}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            long a = sc.nextLong();
            long b = sc.nextLong();

            // 結束條件
            if (a == 0 && b == 0) {
                break;
            }

            if (a >= b) {
                System.out.println(a);
            } else {
                System.out.println(b);
            }
        }

        sc.close();
    }
}

