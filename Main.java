import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Enter height:");
        double height=scanner.nextDouble();
        System.out.println("Enter base:");
        double base=scanner.nextDouble();
        System.out.println("Enter Side1:");
        double side1=scanner.nextDouble();
        System.out.println("Enter Side2:");
        double side2=scanner.nextDouble();

        
        Triangle triangle=new Triangle(base,height,side1,side2);
        
        System.out.println("Area: "+triangle.calculateArea());
        System.out.println("Perimeter: "+triangle.calculatePerimeter());

        scanner.close();
    }
}
