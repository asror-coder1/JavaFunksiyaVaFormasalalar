//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // 1-masala: sonning 3-darajasi
    static double PowerA3(double x) {
        return Math.pow(x, 3);
    }

    // 2-masala: sonning 2,3,4-darajasi
    static void PowerA234(double x) {
        System.out.println(x + "^2 = " + Math.pow(x, 2));
        System.out.println(x + "^3 = " + Math.pow(x, 3));
        System.out.println(x + "^4 = " + Math.pow(x, 4));
        System.out.println();
    }

    // 3-masala: 2 ta sonning arifmetik va geometrik o‘rtachasi
    static void MEAN(double a, double b) {
        double arif = (a + b) / 2;
        double geo = Math.sqrt(a * b);
        System.out.println("Sonlar: " + a + " va " + b);
        System.out.println("  Arifmetik = " + arif);
        System.out.println("  Geometrik = " + geo);
        System.out.println();
    }

    // 4-masala: teng tomonli uchburchak perimetri va yuzi
    static void Triangle(double a) {
        double p = 3 * a;
        double s = (Math.sqrt(3) / 4) * a * a;
        System.out.println("Tomon = " + a);
        System.out.println("  Perimetr = " + p);
        System.out.println("  Yuza = " + s);
        System.out.println();
    }

    // 5-masala: to‘g‘ri to‘rtburchak perimetri va yuzi
    static void RectPS(int x1, int y1, int x2, int y2) {
        int width = Math.abs(x2 - x1);
        int height = Math.abs(y2 - y1);
        int p = 2 * (width + height);
        int s = width * height;

        System.out.println("Koordinatalar: (" + x1 + "," + y1 + "), (" + x2 + "," + y2 + ")");
        System.out.println("  Perimetr = " + p);
        System.out.println("  Yuza = " + s);
        System.out.println();
    }

    // 6-masala: son raqamlari soni va yig‘indisi
    static void DigitCountSum(int n) {
        int count = 0, sum = 0, temp = n;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
            count++;
        }
        System.out.println("Son: " + n);
        System.out.println("  Raqamlar soni = " + count);
        System.out.println("  Raqamlar yig‘indisi = " + sum);
        System.out.println();
    }

    // Asosiy metod
    public static void main(String[] args) {
        System.out.println("=== 1-MASALA ===");
        System.out.println("A^3 = " + PowerA3(2));
        System.out.println("B^3 = " + PowerA3(3));
        System.out.println("C^3 = " + PowerA3(4));
        System.out.println("D^3 = " + PowerA3(5));
        System.out.println("E^3 = " + PowerA3(6));
        System.out.println();

        System.out.println("=== 2-MASALA ===");
        PowerA234(2);
        PowerA234(3);
        PowerA234(4);

        System.out.println("=== 3-MASALA ===");
        MEAN(4, 9);
        MEAN(4, 16);
        MEAN(4, 25);

        System.out.println("=== 4-MASALA ===");
        Triangle(6);
        Triangle(10);

        System.out.println("=== 5-MASALA ===");
        RectPS(1, 2, 6, 7);
        RectPS(0, 0, 10, 5);

        System.out.println("=== 6-MASALA ===");
        DigitCountSum(12345);
        DigitCountSum(987654);
    }
}
