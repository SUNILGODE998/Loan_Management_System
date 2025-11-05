package com.hdfc.bank.service;

import com.hdfc.bank.models.Homeloan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;

public class LoanService {

    public void printEMIDetails (Loan loan){
        if (loan instanceof Homeloan)
        {
                Homeloan h1 = (Homeloan) loan;
                h1.printDetails();
        } else if (loan instanceof PersonalLoan) {
                PersonalLoan p1 = (PersonalLoan) loan;
                p1.printDetails();
        }

        System.out.println("Calculated EMI: " + loan.calculateEMI());

    }

}
