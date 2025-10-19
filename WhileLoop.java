// --- While Loop Implementation ---

// A = P(1 + r)^t

amount = principal; 
int yearCounter = 1;

System.out.println("\n--- Investment using While Loop ---");
System.out.printf("Initial Principal: %.2f%n", principal);

while (yearCounter <= time)
{
    // Formula: amount = amount * (1 + rate)
    amount = amount * (1.0 + rate);
    System.out.printf("Value after Year %d: %.2f%n", yearCounter, amount);
    
    yearCounter++;
}
// 