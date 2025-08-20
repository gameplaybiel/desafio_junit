package br.desafio.loans.domain;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class LoanTest {

    @Mock
    private Customer customer;

    @InjectMocks
    private Loan loan;

    @Nested
    class isPersonalLoanAvaliable {
        @Test
        void shouldBeAvaliableWhenIncomeIsEqualOrLess3k(){
            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            assertTrue(loan.isPersonalLoanAvaliable());
        }

        @Test
        void shouldBeAvaliableWhenIncomeIsBetween3kAnd5kAndAgeIsLessThan30AndLocationIsSP(){
            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);
            doReturn(true).when(customer).isIncomeBetween(3000.0, 5000.0);
            doReturn(true).when(customer).isAgeLowerThan(30);
            doReturn(true).when(customer).isFromLocation("SP");

            assertTrue(loan.isPersonalLoanAvaliable());
        }
    }

    @Nested
    class isGuaranteedLoanAvaliable {
        @Test
        void shouldBeAvaliableWhenIncomeIsEqualOrLess3k(){
            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            assertTrue(loan.isGuaranteedLoanAvaliable());
        }

        @Test
        void shouldBeAvaliableWhenIncomeIsBetween3kAnd5kAndAgeIsLessThan30AndLocationIsSP(){
            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);
            doReturn(true).when(customer).isIncomeBetween(3000.0, 5000.0);
            doReturn(true).when(customer).isAgeLowerThan(30);
            doReturn(true).when(customer).isFromLocation("SP");

            assertTrue(loan.isPersonalLoanAvaliable());
        }
    }

    @Nested
    class isConsigmentLoanAvaliable {
        @Test
        void shouldBeAvailableWhenIncomeIsEqualOrGreaterThan5k() {

            doReturn(true).when(customer).isIncomeEqualOrGreaterThan(5000.0);

            assertTrue(loan.isConsigmentLoanAvaliable());
        }

        @Test
        void shouldNotBeAvaliableWhenIncomeIsEqualTo4k(){
            doReturn(false).when(customer).isIncomeEqualOrGreaterThan(5000.0);

            assertFalse(loan.isConsigmentLoanAvaliable());
        }
    }

    @Nested
    class getPersonalLoanInterestRate {
        @Test
        void shouldTheInterestRateBe4() {

            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            assertEquals(4.0, loan.getPersonalLoanInterestRate());
        }

        @Test
        void shouldThrowExceptionWhenIsNotAvaliable() {

            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);

            assertThrows(LoanNotAvaliableException.class, () -> loan.getPersonalLoanInterestRate());
        }
    }

    @Nested
    class getGuaranteedLoanInterestRate {
        @Test
        void shouldTheInterestRateBe4() {

            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            assertEquals(3.0, loan.getGuaranteedLoanInterestRate());
        }

        @Test
        void shouldThrowExceptionWhenIsNotAvaliable() {

            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);

            assertThrows(LoanNotAvaliableException.class, () -> loan.getGuaranteedLoanInterestRate());
        }
    }

    @Nested
    class getConsigmentLoanInterestRate {
        @Test
        void shouldTheInterestRateBe2() {

            doReturn(true).when(customer).isIncomeEqualOrGreaterThan(5000.0);

            assertEquals(2.0, loan.getConsigmentLoanInterestRate());
        }

        @Test
        void shouldThrowExceptionWhenIsNotAvaliable() {

            doReturn(false).when(customer).isIncomeEqualOrGreaterThan(5000.0);

            assertThrows(LoanNotAvaliableException.class, () -> loan.getConsigmentLoanInterestRate());
        }
    }
}