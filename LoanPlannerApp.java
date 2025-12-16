import java.io.*;
import java.util.*;

class Installment implements Serializable {
    int month;
    double emi, interest, principal, balance;

    Installment(int month, double emi, double interest, double principal, double balance) {
        this.month = month;
        this.emi = emi;
        this.interest = interest;
        this.principal = principal;
        this.balance = balance;
    }
}

class Prepayment {
    int month;
    double amount;

    Prepayment(int month, double amount) {
        this.month = month;
        this.amount = amount;
    }
}

interface RatePolicy {
    double monthlyRate(double annualRate);
}

class FixedRatePolicy implements RatePolicy {
    public double monthlyRate(double annualRate) {
        return annualRate / 12.0 / 100.0;
    }
}

class InvalidTenureException extends RuntimeException {
    InvalidTenureException(String msg) {
        super(msg);
    }
}

class PrepaymentExceedsBalanceException extends RuntimeException {
    PrepaymentExceedsBalanceException(String msg) {
        super(msg);
    }
}

abstract class Loan implements Serializable {
    protected double principal;
    protected double annualRate;
    protected int tenure;
    protected RatePolicy ratePolicy;
    protected List<Prepayment> prepayments = new ArrayList<>();

    Loan(double principal, double annualRate, int tenure, RatePolicy ratePolicy) {
        if (tenure <= 0)
            throw new InvalidTenureException("Tenure must be positive");
        this.principal = principal;
        this.annualRate = annualRate;
        this.tenure = tenure;
        this.ratePolicy = ratePolicy;
    }

    public void addPrepayment(int month, double amount) {
        prepayments.add(new Prepayment(month, amount));
    }

    protected double calculateEMI() {
        double r = ratePolicy.monthlyRate(annualRate);
        if (r == 0) return principal / tenure; // Handle 0% interest case
        return principal * r * Math.pow(1 + r, tenure)
                / (Math.pow(1 + r, tenure) - 1);
    }

    public abstract List<Installment> generateSchedule(boolean applyPrepayment);
}

class PersonalLoan extends Loan {
    PersonalLoan(double principal, double annualRate, int tenure) {
        super(principal, annualRate, tenure, new FixedRatePolicy());
    }

    @Override
    public List<Installment> generateSchedule(boolean applyPrepayment) {
        List<Installment> schedule = new ArrayList<>();
        double balance = principal;
        double r = ratePolicy.monthlyRate(annualRate);
        double emi = calculateEMI();

        for (int m = 1; m <= tenure && balance > 0; m++) {
            // Apply prepayments first
            if (applyPrepayment) {
                for (Prepayment p : prepayments) {
                    if (p.month == m) {
                        if (p.amount > balance)
                            throw new PrepaymentExceedsBalanceException(
                                    "Prepayment exceeds remaining balance");
                        balance -= p.amount;
                    }
                }
            }

            // Calculate interest on current balance
            double interest = balance * r;
            double principalPaid = emi - interest;
            
            // Ensure principal paid doesn't exceed balance
            if (principalPaid > balance) {
                principalPaid = balance;
            }
            
            balance -= principalPaid;
            if (balance < 0) balance = 0;

            schedule.add(new Installment(
                    m, emi, interest, principalPaid, Math.max(balance, 0)));
        }
        return schedule;
    }
}

class VehicleLoan extends Loan {
    VehicleLoan(double principal, double annualRate, int tenure) {
        super(principal, annualRate, tenure, new FixedRatePolicy());
    }

    @Override
    public List<Installment> generateSchedule(boolean applyPrepayment) {
        List<Installment> schedule = new ArrayList<>();
        double balance = principal;
        double r = ratePolicy.monthlyRate(annualRate);
        double emi = calculateEMI();

        for (int m = 1; m <= tenure && balance > 0; m++) {
            if (applyPrepayment) {
                for (Prepayment p : prepayments) {
                    if (p.month == m) {
                        if (p.amount > balance)
                            throw new PrepaymentExceedsBalanceException(
                                    "Prepayment exceeds remaining balance");
                        balance -= p.amount;
                    }
                }
            }

            double interest = balance * r;
            double principalPaid = emi - interest;
            if (principalPaid > balance)
                principalPaid = balance;

            balance -= principalPaid;
            if (balance < 0) balance = 0;

            schedule.add(new Installment(
                    m, emi, interest, principalPaid, Math.max(balance, 0)));
        }
        return schedule;
    }
}

class HomeLoan extends Loan {
    HomeLoan(double principal, double annualRate, int tenure) {
        super(principal, annualRate, tenure, new FixedRatePolicy());
    }

    @Override
    public List<Installment> generateSchedule(boolean applyPrepayment) {
        List<Installment> schedule = new ArrayList<>();
        double balance = principal;
        double r = ratePolicy.monthlyRate(annualRate);
        double emi = calculateEMI();

        for (int m = 1; m <= tenure && balance > 0; m++) {
            if (applyPrepayment) {
                for (Prepayment p : prepayments) {
                    if (p.month == m) {
                        if (p.amount > balance)
                            throw new PrepaymentExceedsBalanceException(
                                    "Prepayment exceeds remaining balance");
                        balance -= p.amount;
                    }
                }
            }

            double interest = balance * r;
            double principalPaid = emi - interest;
            if (principalPaid > balance)
                principalPaid = balance;

            balance -= principalPaid;
            if (balance < 0) balance = 0;

            schedule.add(new Installment(
                    m, emi, interest, principalPaid, Math.max(balance, 0)));
        }
        return schedule;
    }
}

class EducationLoan extends Loan {
    EducationLoan(double principal, double annualRate, int tenure) {
        super(principal, annualRate, tenure, new FixedRatePolicy());
    }

    @Override
    public List<Installment> generateSchedule(boolean applyPrepayment) {
        List<Installment> schedule = new ArrayList<>();
        double balance = principal;
        double r = ratePolicy.monthlyRate(annualRate);
        double emi = calculateEMI();

        for (int m = 1; m <= tenure && balance > 0; m++) {
            if (applyPrepayment) {
                for (Prepayment p : prepayments) {
                    if (p.month == m) {
                        if (p.amount > balance)
                            throw new PrepaymentExceedsBalanceException(
                                    "Prepayment exceeds remaining balance");
                        balance -= p.amount;
                    }
                }
            }

            double interest = balance * r;
            double principalPaid = emi - interest;
            if (principalPaid > balance)
                principalPaid = balance;

            balance -= principalPaid;
            if (balance < 0) balance = 0;

            schedule.add(new Installment(
                    m, emi, interest, principalPaid, Math.max(balance, 0)));
        }
        return schedule;
    }
}

class ReportBuilder {
    static void exportCSV(List<Installment> schedule, String loanType) throws Exception {
        try (PrintWriter pw = new PrintWriter(loanType.toLowerCase() + "_amortization.csv")) {
            pw.println("Month,EMI,Interest,Principal,Balance");
            for (Installment i : schedule) {
                pw.printf("%d,%.2f,%.2f,%.2f,%.2f%n",
                        i.month, i.emi, i.interest, i.principal, i.balance);
            }
        }
    }

    static void exportSavings(double saved, String loanType) throws Exception {
        try (PrintWriter pw = new PrintWriter(loanType.toLowerCase() + "_savings.txt")) {
            pw.println("Interest Saved: ₹" + String.format("%.2f", saved));
        }
    }
}

class ConsolePrinter {
    static void printSchedule(List<Installment> schedule) {
        System.out.printf("%-6s %-10s %-10s %-10s %-10s%n",
                "Month", "EMI", "Interest", "Principal", "Balance");
        System.out.println("-------------------------------------------------------");

        for (Installment i : schedule) {
            System.out.printf("%-6d %-10.2f %-10.2f %-10.2f %-10.2f%n",
                    i.month, i.emi, i.interest, i.principal, i.balance);
        }
    }
}

public class LoanPlannerApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Welcome to Multi-Loan EMI Planner ===\n");

        // Loan Type Selection using Switch with FIXED rates
        System.out.println("Select Loan Type (Fixed Rates):");
        System.out.println("1. Personal Loan (7%)");
        System.out.println("2. Vehicle Loan (7.5%)");
        System.out.println("3. Home Loan (6%)");
        System.out.println("4. Education Loan (4%)");
        
        System.out.print("Enter choice (1-4): ");
        int choice = sc.nextInt();

        Loan loan = null;
        String loanType = "";
        double fixedRate = 0;

        switch (choice) {
            case 1:
                loanType = "Personal";
                fixedRate = 7.0;
                break;
            case 2:
                loanType = "Vehicle";
                fixedRate = 7.5;
                break;
            case 3:
                loanType = "Home";
                fixedRate = 6.0;
                break;
            case 4:
                loanType = "Education";
                fixedRate = 4.0;
                break;
            default:
                System.out.println("Invalid choice! Using Home Loan (6%).");
                loanType = "Home";
                fixedRate = 6.0;
                break;
        }

        System.out.println("\n--- " + loanType + " Loan Details (Fixed " + fixedRate + "% Rate) ---");
        System.out.print("Enter loan amount (₹): ");
        double amount = sc.nextDouble();

        System.out.print("Enter tenure (months): ");
        int months = sc.nextInt();

        // Create actual loan instance with FIXED rate
        switch (choice) {
            case 1: loan = new PersonalLoan(amount, fixedRate, months); break;
            case 2: loan = new VehicleLoan(amount, fixedRate, months); break;
            case 3: loan = new HomeLoan(amount, fixedRate, months); break;
            case 4: loan = new EducationLoan(amount, fixedRate, months); break;
            default: loan = new HomeLoan(amount, fixedRate, months); break;
        }

        System.out.println("\nLoan created: ₹" + String.format("%.2f", amount) + 
                          " @ " + fixedRate + "% for " + months + " months");
        System.out.println("Monthly EMI: ₹" + String.format("%.2f", loan.calculateEMI()));

        System.out.print("\nHow many prepayments? ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Prepayment month " + (i+1) + ": ");
            int m = sc.nextInt();
            System.out.print("Prepayment amount (₹): ");
            loan.addPrepayment(m, sc.nextDouble());
        }

        List<Installment> normal = loan.generateSchedule(false);
        List<Installment> prepaid = loan.generateSchedule(true);

        double interestNormal = normal.stream()
                .mapToDouble(i -> i.interest).sum();
        double interestPrepaid = prepaid.stream()
                .mapToDouble(i -> i.interest).sum();

        double saved = interestNormal - interestPrepaid;

        System.out.println("\n" + loanType + " Loan finishes in " + prepaid.size() + " months");
        System.out.println("Total Interest without prepayment: ₹" + String.format("%.2f", interestNormal));
        System.out.println("Total Interest with prepayment: ₹" + String.format("%.2f", interestPrepaid));
        System.out.println("Interest saved by prepayment: ₹" + String.format("%.2f", saved));

        System.out.print("\nView monthly schedule on screen? (1=Yes, 2=No): ");
        int viewChoice = sc.nextInt();
        if (viewChoice == 1) {
            ConsolePrinter.printSchedule(prepaid);
        }

        ReportBuilder.exportCSV(prepaid, loanType);
        ReportBuilder.exportSavings(saved, loanType);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(loanType.toLowerCase() + "_loan.ser"));
        oos.writeObject(loan);
        oos.close();

        System.out.println("\n✅ Reports exported successfully!");
        System.out.println(loanType.toLowerCase() + "_amortization.csv - Schedule");
        System.out.println(loanType.toLowerCase() + "_savings.txt - Savings");
        System.out.println(loanType.toLowerCase() + "_loan.ser - Loan data");
        
        sc.close();
}
}
