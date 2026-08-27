import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < 4; i++) {
            System.out.print("Enter an integer x: ");
            int x = input.nextInt();

            double[] values = {
                    Math.log(x),
                    x * Math.log(x),
                    x * x,
                    x * x * x,
                    x * x * x * x,
                    2 * x,
                    3 * x,
                    Math.pow(x, x)
            };

            for (double value : values) {
                System.out.println(value);
            }

            System.out.println();
        }

        input.close();
    }
}
