import java.util.Scanner;

public class CreditRiskAssessment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CREDIT RISK ASSESSMENT SYSTEM ===\n");

        // Step 1: Take user input
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Annual Income (in ₹): ");
        double income = sc.nextDouble();

        System.out.print("Enter Loan Amount (in ₹): ");
        double loanAmount = sc.nextDouble();

        System.out.print("Enter Credit Score (300 - 850): ");
        int creditScore = sc.nextInt();

        System.out.print("Enter Years of Employment: ");
        int employmentYears = sc.nextInt();

        // Step 2: Calculate risk score
        double riskScore = 0;

        // Credit Score contribution
        if (creditScore >= 750) riskScore += 1;
        else if (creditScore >= 650) riskScore += 2;
        else riskScore += 3;

        // Income to Loan ratio
        double ratio = loanAmount / income;
        if (ratio < 0.3) riskScore += 1;
        else if (ratio < 0.6) riskScore += 2;
        else riskScore += 3;

        // Employment stability
        if (employmentYears > 5) riskScore += 1;
        else if (employmentYears >= 2) riskScore += 2;
        else riskScore += 3;

        // Age factor (optional)
        if (age < 25) riskScore += 2;
        else if (age <= 40) riskScore += 1;
        else riskScore += 2;

        // Step 3: Determine risk category
        String riskCategory;
        if (riskScore <= 5) riskCategory = "LOW RISK";
        else if (riskScore <= 8) riskCategory = "MEDIUM RISK";
        else riskCategory = "HIGH RISK";

        // Step 4: Display result
        System.out.println("\n--- RESULT ---");
        System.out.println("Customer Name: " + name);
        System.out.println("Calculated Risk Score: " + riskScore);
        System.out.println("Risk Category: " + riskCategory);
        System.out.println("\nRecommendation: " + getRecommendation(riskCategory));

        System.out.println("\nThank you for using the Credit Risk Assessment System!");
        sc.close();
    }

    // Step 5: Provide recommendation based on category
    public static String getRecommendation(String category) {
        switch (category) {
            case "LOW RISK":
                return "Loan Approved with Standard Interest Rate.";
            case "MEDIUM RISK":
                return "Loan Approved with Slightly Higher Interest Rate.";
            case "HIGH RISK":
                return "Loan Application Rejected due to High Risk.";
            default:
                return "Invalid Risk Category.";
        }
    }
}
