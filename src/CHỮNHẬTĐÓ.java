import java.util.Scanner;

public class CHỮNHẬTĐÓ {
    public static void main(String[] args) {
        int width;
        int height =10;
        Scanner key = new Scanner(System.in);
        System.out.println("Input width=");
        width = key.nextInt();
        System.out.println("Input height=");
        System.out.println("Perimeter="+(width+height)*2);
        System.out.println("Area="+width*height);

    }
}
