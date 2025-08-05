import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.showDetails();
        System.out.println();
        System.out.println("Bonus (base 5000): " + employee.calculateBonus(5000));
        System.out.println("Bonus (base 5000, rating 5): " + employee.calculateBonus(5000, 5));


        StringAnalyzer SA = new StringAnalyzer();
        SA.analyze();

        Scanner sc = new Scanner(System.in);
        int n = 5;
        float avg = 0;
        int sum = 0;

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Scorcs =");
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            sum += arr[i];
            avg = (float)sum / n;
            if (max < arr[i]) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Avg:" + avg + "| Max:" + max + "| Min:" + min);
        int size = 3;
        int[][] table = new int[size][size];

        for (int a = 1; a <= size; a++) {
            for (int b = 1; b <= size; b++) {
                table[a - 1][b - 1] = a * b;
            }
        }

        System.out.println("3x3 Multiplication Table:");
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                System.out.print(table[x][y] + "\t");  // tab for spacing
            }
            System.out.println();
        }
        int sumargs=0;
        for(String arg:args){
                sumargs+=Integer.parseInt(arg);
        }
        System.out.println("Sum for args :" + sumargs);
    }
}