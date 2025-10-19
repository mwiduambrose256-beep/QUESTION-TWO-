import java.util.Scanner;

public class MirrorFocalLength {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double u, v, f;
        
        
        System.out.println("--- Concave Mirror Focal Length Calculator ---");
        
        
        System.out.print("Enter object distance u (in cm, should be negative): ");
        if (scanner.hasNextDouble()) {
             u = scanner.nextDouble();
   
             u = -Math.abs(u); 
        } else {
             System.out.println("Invalid input for object distance. Exiting.");
             scanner.close();
             return;
        }


        System.out.print("Enter image distance v (in cm): ");
        if (scanner.hasNextDouble()) {
             v = scanner.nextDouble();
        } else {
             System.out.println("Invalid input for image distance. Exiting.");
             scanner.close();
             return;
        }
        
       
        if (u == 0 || v == 0 || (1/v + 1/u) == 0) {
            System.out.println("Calculation impossible: Object or Image distance is zero, or the sum of reciprocals is zero.");
            scanner.close();
            return;
        }
        
    
        // f = 1 / (1/v + 1/u)
        double reciprocalSum = (1.0 / v) + (1.0 / u);
        f = 1.0 / reciprocalSum;


        
       
        final double MIN_FOCAL_LENGTH = 9.0;
        final double MAX_FOCAL_LENGTH = 11.0;
        
        System.out.println("\n--- Results ---");
        System.out.printf("Object Distance (u): %.2f cm%n", u);
        System.out.printf("Image Distance (v): %.2f cm%n", v);
        System.out.printf("Calculated Focal Length (f): %.2f cm%n", f);
        
        // Check acceptability
        if (f >= MIN_FOCAL_LENGTH && f <= MAX_FOCAL_LENGTH) {
            System.out.println("VERIFICATION: The mirror IS ACCEPTABLE (Focal length is between 9.0cm and 11.0cm inclusive).");
        } else {
            System.out.println("VERIFICATION: The mirror is NOT acceptable (Focal length is outside the range 9.0cm to 11.0cm).");
        }

        scanner.close();
    }
}