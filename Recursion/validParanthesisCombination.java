import java.util.Scanner;

public class validParanthesisCombination {

    public static void generatePoss(int n, int opc, int clc, String str) {
        if (opc == n && clc == n) {
            System.out.println(str);
            return;
        }
        if (opc < n) {
            generatePoss(n, opc + 1, clc, str + "(");
        }
        if (clc < opc) {
            generatePoss(n, opc, clc + 1, str + ")");
        }
    }

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        n = sc.nextInt();
        generatePoss(n, 0, 0, "");
    }
}
