import java.util.Scanner;

public class Box{
    public static void main(String[] args) {
        int l,b,h,vol;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length:");
        l = sc.nextInt();
        System.out.println("Enter breadth:");
        b = sc.nextInt();
        System.out.println("Enter height:");
        h = sc.nextInt();
        vol = l*b*h;
        System.out.println("Volume of the box is: " + vol);
    }
}