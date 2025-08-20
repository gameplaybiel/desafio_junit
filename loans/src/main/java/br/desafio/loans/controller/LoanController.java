package br.desafio.loans.controller;

import br.desafio.loans.controller.dto.CustomerLoanRequest;
import br.desafio.loans.controller.dto.CustomerLoanResponse;
import br.desafio.loans.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping(value = "/customer-loans")
    public ResponseEntity<CustomerLoanResponse> customerLoans(@RequestBody @Valid CustomerLoanRequest loanRequest){
        var loanResponse = loanService.checkLoanAvaliability(loanRequest);
        return ResponseEntity.ok(loanResponse);
    }
}
