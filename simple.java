import java.util.Scanner;
public interface simple {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter the annual interest rate %: ");
        double rate = input.nextDouble();

        System.out.println("Enter the year: ");
        double time = input.nextDouble();

        System.out.println("Enter interest is compound: ");
        int n = input.nextInt();

        double R = rate / 100;
        double amount = principal * Math.pow(1 + (R / n), n * time);
        double compoundInterest = amount - principal;

        System.out.println("Calculation Results");
        System.out.printf("Total Amount (A): %.2f%n", amount);
        System.out.printf("Compound Interest only: %.2f%n", compoundInterest);

        input.close();
       

    }
}
