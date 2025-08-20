package br.desafio.loans.controller.dto;

import br.desafio.loans.domain.LoanType;

public record LoanResponse(LoanType type, Double interestRate) {
}
