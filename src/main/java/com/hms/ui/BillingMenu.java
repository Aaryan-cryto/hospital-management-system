package com.hms.ui;

import com.hms.model.Bill;
import com.hms.service.BillingService;
import com.hms.util.HospitalException;
import com.hms.util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Console UI for Billing Management operations.
 *
 * OOP Concepts Demonstrated:
 * - CLASSES & OBJECTS: Dedicated UI class for billing workflows.
 * - EXCEPTION HANDLING: All errors are caught and shown as friendly messages.
 *
 * @author HMS Team
 */
public class BillingMenu {

    private final BillingService billingService;
    private final Scanner scanner;

    public BillingMenu(Scanner scanner) {
        this.billingService = new BillingService();
        this.scanner = scanner;
    }

    /** Displays the billing management sub-menu. */
    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║       BILLING MANAGEMENT             ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Generate Bill for Appointment    ║");
            System.out.println("║  2. View All Bills                   ║");
            System.out.println("║  3. View Pending (Unpaid) Bills      ║");
            System.out.println("║  4. Mark Bill as Paid                ║");
            System.out.println("║  5. Back to Main Menu                ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = InputValidator.parseIntSafe(scanner.nextLine());
            switch (choice) {
                case 1 -> generateBill();
                case 2 -> viewAllBills();
                case 3 -> viewPendingBills();
                case 4 -> markBillPaid();
                case 5 -> back = true;
                default -> System.out.println("⚠ Invalid choice. Please enter 1-5.");
            }
        }
    }

    /** Generates a bill for a completed appointment. */
    private void generateBill() {
        try {
            System.out.println("\n── Generate Bill ──");

            System.out.print("Appointment ID: ");
            int appointmentId = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(appointmentId)) {
                System.out.println("⚠ Invalid Appointment ID."); return;
            }

            System.out.print("Amount (₹): ");
            double amount = InputValidator.parseDoubleSafe(scanner.nextLine());
            if (!InputValidator.isValidAmount(amount) || amount <= 0) {
                System.out.println("⚠ Amount must be greater than zero."); return;
            }

            int billId = billingService.generateBill(appointmentId, amount);
            System.out.println("✅ Bill generated successfully! Bill ID: " + billId);

        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Displays all bills. */
    private void viewAllBills() {
        try {
            List<Bill> bills = billingService.getAllBills();
            if (bills.isEmpty()) {
                System.out.println("\nNo bills found.");
                return;
            }
            System.out.println("\n── All Bills (" + bills.size() + ") ──");
            for (Bill b : bills) {
                System.out.println("  " + b);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Displays only unpaid bills. */
    private void viewPendingBills() {
        try {
            List<Bill> pending = billingService.getPendingBills();
            if (pending.isEmpty()) {
                System.out.println("\n🎉 No pending bills — all paid up!");
                return;
            }
            System.out.println("\n── Pending Bills (" + pending.size() + ") ──");
            for (Bill b : pending) {
                System.out.println("  " + b);
            }
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /** Marks a bill as paid. */
    private void markBillPaid() {
        try {
            System.out.print("\nEnter Bill ID to mark as paid: ");
            int id = InputValidator.parseIntSafe(scanner.nextLine());
            if (!InputValidator.isPositive(id)) {
                System.out.println("⚠ Invalid ID."); return;
            }
            billingService.payBill(id);
            System.out.println("✅ Bill #" + id + " has been marked as PAID.");
        } catch (HospitalException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
