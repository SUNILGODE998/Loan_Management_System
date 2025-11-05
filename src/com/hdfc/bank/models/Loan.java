package com.hdfc.bank.models;

public abstract  class Loan {

    private String customerName;
    private double loanAmount;
    private final int loanId;
    private final static String BANK_NAME = "HDFC Life";

    public Loan(double loanAmount, String customerName, int loanId) {
        this.loanAmount = loanAmount;
        this.customerName = customerName;
        this.loanId = loanId;
    }

    public int getLoanId() {
        return loanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();


    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                " | Customer: " + customerName +
                " | Loan Amount: " + loanAmount +
                " | EMI: " + String.format("%.2f", calculateEMI());
    }

    public void printDetails()
    {
        System.out.println("Loan ID: " + loanId + " | Customer: " + customerName);
    }

}
