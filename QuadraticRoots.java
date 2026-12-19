public class QuadraticRoots {
    public static void main(String[] args) {
        int a = 1, b = -7, c = 4;
        double discriminant = b * b - 4 * a * c;
        System.out.println("Discriminant: " + discriminant);
        if (discriminant > 0) {
            System.out.println("Two real roots exist.");
        } else if (discriminant == 0) {
            System.out.println("One repeated real root exists.");
        } else {
            System.out.println("No real roots exist.");
        }

        double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
        double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
        System.out.println("Root 1: " + root1);
        System.out.println("Root 2: " + root2);
    }
}
