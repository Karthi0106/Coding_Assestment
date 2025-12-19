//With a single integer as the input, generate the following until a = x [series of numbers as shown in below examples]     
// Output: (examples)     
// 1) input a = 1, then output : 1     
// 2) input a = 2, then output : 1, 3     
// 3) input a = 3, then output : 1, 3, 5     
//  4) input a = 4, then output : 1, 3, 5, 7     .     .     
// 5) input a = x, then output : 1, 3, 5, 7, .......

//-----code----

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int terms;
        if (a % 2 == 0) {
            terms = a - 1;
        } else {
            terms = a;
        }

        for (int i = 1; i <= terms; i++) {
            System.out.print(2 * i - 1);
            if (i < terms) {
                System.out.print(", ");
            }
        }
    }
}

    