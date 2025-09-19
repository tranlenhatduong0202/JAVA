import java.util.Scanner;
public class MATHCLASS {
        public static void main(String[] args) {
            double n;
            System.out.println("Input n=");
            Scanner key = new Scanner(System.in);
            n=key.nextDouble();
            Double sinx = Math.sin(n);
            Double cosx = Math.cos(n);
            Double can = Math.sqrt(n);
            System.out.println("Sin =" +sinx);
            System.out.println("Can=" +can);
        }
    }