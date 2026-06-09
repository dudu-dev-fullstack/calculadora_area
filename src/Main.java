import java.util.Locale;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double m1, m2, area, preco, mqua;
        m1 = sc.nextDouble();
        m2 = sc.nextDouble();
        mqua = sc.nextDouble();
        area = m1 * m2;
        preco = area * mqua;
        System.out.printf("%nA largura da area retangular e %.1f e o comprimento e %.1f%n", m1, m2);
        System.out.printf("%nA area desse retangulo: %.2f%n", area);
        System.out.printf("%nO valor total que tera que pagar sera de %.2f", preco);
    }
}