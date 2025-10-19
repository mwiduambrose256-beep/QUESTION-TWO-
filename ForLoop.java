// Initialize variables for the SACCO investment calculation

double principal = 1000.00; 
double rate = 0.05;        
int time = 5;              
double amount = principal;  

// --- For Loop Implementation ---

// A = P(1 + r)^t

amount = principal; // Reset amount for calculation
System.out.println("--- Investment using For Loop ---");
System.out.printf("Initial Principal: %.2f%n", principal);

for (int year = 1; year <= time; year++)
{
    // Formula: amount = principal * (1 + rate)^year
    // The simplified iterative calculation for one year:
    amount = amount * (1.0 + rate);
    System.out.printf("Value after Year %d: %.2f%n", year, amount);
}
