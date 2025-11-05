package com.hdfc.bank.models;

public class PersonalLoan extends Loan {

    private String purpose;

    public String getPropertyAddress() {
        return purpose;
    }

    public void setPropertyAddress(String purpose) {
        this.purpose = purpose;
    }

    public PersonalLoan(double loanAmount, String customerName, int loanId, String purpose) {
        super(loanAmount, customerName, loanId);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        double rate = 0.12; // 8% annual
        int tenure = 10 * 12; // 10 years in months
        double monthlyRate = rate / 12;
        return (getLoanAmount() * monthlyRate * Math.pow(1 + monthlyRate, tenure)) /
                (Math.pow(1 + monthlyRate, tenure) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Loan Purpose: " + purpose);
    }
}
