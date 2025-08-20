package br.desafio.loans.service;

import br.desafio.loans.controller.dto.CustomerLoanRequest;
import br.desafio.loans.controller.dto.CustomerLoanResponse;
import br.desafio.loans.controller.dto.LoanResponse;
import br.desafio.loans.domain.Loan;
import br.desafio.loans.domain.LoanType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {

    public CustomerLoanResponse checkLoanAvaliability(CustomerLoanRequest loanRequest){
        var customer = loanRequest.toCustomer();
        var loan = new Loan(customer);

        List<LoanResponse> loans = new ArrayList<>();

        if(loan.isPersonalLoanAvaliable()){
            loans.add(new LoanResponse(LoanType.PERSONAL, loan.getPersonalLoanInterestRate()));
        }

        if(loan.isConsigmentLoanAvaliable()){
            loans.add(new LoanResponse(LoanType.CONSIGMENT, loan.getConsigmentLoanInterestRate()));
        }

        if(loan.isGuaranteedLoanAvaliable()){
            loans.add(new LoanResponse(LoanType.GUARANTEED, loan.getGuaranteedLoanInterestRate()));
        }

        return new CustomerLoanResponse(loanRequest.name(), loans);
    }
}
