import java.util.Scanner;
public class IT25101277Q5{
public static void main(String[]args){

 int n1 = 3, n2 = 4, n3 = 5, n4 = 7, n5 = 2, n6 = 8;

        System.out.println("1. "+square(add(multiply(3, 4), multiply(5, 7))));

        System.out.println("2. "+add(square(add(4, 7)), square(add(8, 3))));
    }

    public static int add(int num1, int num2) {
        int sum;
        return sum = num1 + num2;
    }

    public static int multiply(int num1, int num2) {
        int multiplyres;
        return multiplyres = num1 * num2;
    }

    public static int square(int num) {
        int squareres;
        return squareres = num * num;
    }
}