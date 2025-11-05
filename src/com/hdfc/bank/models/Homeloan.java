package com.hdfc.bank.models;

public class Homeloan extends Loan{

    private String propertyAddress;

    public String getPropertyAddress() {
        return propertyAddress;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }

    public Homeloan(double loanAmount, String customerName, int loanId, String propertyAddress) {
        super(loanAmount, customerName, loanId);
        this.propertyAddress = propertyAddress;
    }


    @Override
    public double calculateEMI() {
        double rate = 0.08; // 8% annual
        int tenure = 20 * 12; // 20 years in months
        double monthlyRate = rate / 12;
        return (getLoanAmount() * monthlyRate * Math.pow(1 + monthlyRate, tenure)) /
                (Math.pow(1 + monthlyRate, tenure) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Property Address: " + propertyAddress);
    }

    public  void applyInsurance()
    {
        System.out.println("HomeLoan insurance applied");
    }

    public void applyInsurance(double coverageAmount) {
    System.out.println("HomeLoan insurance applied with coverage amount: " + coverageAmount);
    }




}
