package br.desafio.loans.domain;

public class Loan {
    private Customer  customer;

    public Loan(Customer customer) {
        this.customer = customer;
    }

    public boolean isPersonalLoanAvaliable(){
        return basicLoanAvaliable();
    }

    public boolean isConsigmentLoanAvaliable(){
        return customer.isIncomeEqualOrGreaterThan(5000.0);
    }

    public boolean isGuaranteedLoanAvaliable(){
        return basicLoanAvaliable();
    }

    public double getPersonalLoanInterestRate(){
        if(isPersonalLoanAvaliable()){
            return 4.0;
        }
        throw new LoanNotAvaliableException();
    }

    public double getGuaranteedLoanInterestRate(){
        if(isGuaranteedLoanAvaliable()){
            return 3.0;
        }
        throw new LoanNotAvaliableException();
    }

    public double getConsigmentLoanInterestRate(){
        if(isConsigmentLoanAvaliable()){
            return 2.0;
        }
        throw new LoanNotAvaliableException();
    }

    private boolean basicLoanAvaliable() {
        if(customer.isIncomeEqualOrLowerThan(3000.0)){
            return true;
        }
        return customer.isIncomeBetween(3000.00, 5000.00)
                && customer.isAgeLowerThan(30)
                && customer.isFromLocation("SP");
    }
}
