public class Main {
    public static void main(String[] args) {
        {
            String name = "Julien";
            int age = 67;
            double salary = 670000.41;

            int valA = 2;
            int valB = 4;
            int valC = 18;
            int valD = 21;

            double valADbl = 23.21;
            double valBDbl = 69.67;
            double valCDbl = 43.25;
            double valDAbl = 69.67;

            int sum = 0;
            int product = 0;
            int quotient = 0;
            int difference = 0;
            int modulus = 0;

            double sumDbl = 0.0;
            double productDbl = 0.0;
            double quotientDbl = 0.0;
            double differenceDbl = 0.0;
            double modulusDbl = 0.0;


            sum = valA + valB;

            System.out.println("Sum of " + valA + " and " + valB + " is " + sum);

            product = valA * valB;

            System.out.println("Product of " + valA + " and " + valB + " is " + product);

            quotient = valA / valB;

            System.out.println("Quotient of " + valA + " and " + valB + " is " + quotient);

            modulus = valA % valB;

            System.out.println("Modulus of " + valA + " and " + valB + " is " + modulus);

            System.out.println("You said your name is " + name);

            System.out.println("You said your age is " + age);

            System.out.println("You said your salary is " + salary);
        }
    }
}