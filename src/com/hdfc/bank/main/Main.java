package com.hdfc.bank.main;

import com.hdfc.bank.models.Homeloan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Loan> loans = new ArrayList<>();
        loans.add(new Homeloan(250000, "Rahul",1,"Mumbai"));
        loans.add(new PersonalLoan(500000.0, "Ram",2,"Delhi"));
        loans.add(new Homeloan(5000000.0,  "Aryan",3,"Banglore"));

        // Loop and print using implicit toString()
        System.out.println(" Implicit toString() output:");
        for (Loan loan : loans) {
            System.out.println(loan); // Implicit call to toString()
        }

        // Loop and print using explicit toString()
        System.out.println("\n Explicit toString() output:");
        for (Loan loan : loans) {
            System.out.println(loan.toString());
        }

        // Loop and print EMI separately
        System.out.println("\n EMI breakdown:");
        for (Loan loan : loans) {
            System.out.println("Loan ID: " + loan.getLoanId() +
                    " | EMI: ₹" + String.format("%.2f", loan.calculateEMI()));
        }
    }
}