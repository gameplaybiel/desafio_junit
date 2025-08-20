package br.desafio.loans.domain;

import br.desafio.loans.factory.CustomerFactory;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Nested
    class isIncomeEqualOrLowerThan {
        @Test
        void shouldBeTrueIncomeIsEqual(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeEqualOrLowerThan(5000.0));
        }

        @Test
        void shouldBeTrueIncomeIsLowerThan(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeEqualOrLowerThan(9000.0));
        }

        @Test
        void shouldBeFalseWhenIncomeIsGreaterThanValue(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeEqualOrLowerThan(8000.0));
        }
    }

    @Nested
    class isIncomeEqualOrGreaterThan {
        @Test
        void shouldBeTrueIncomeIsEqual(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeEqualOrGreaterThan(5000.0));
        }

        @Test
        void shouldBeTrueIncomeIsGreaterThan(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeEqualOrGreaterThan(3000.0));
        }

        @Test
        void shouldBeFalseWhenIncomeIsLowerThanValue(){
            var customer = CustomerFactory.build(5000.0);

            assertFalse(customer.isIncomeEqualOrGreaterThan(8000.0));
        }
    }

    @Nested
    class isIncomeBetween{
        @Test
        void shouldBeTrueIncomeIsBetween(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeBetween(3000.0, 8000.0));
        }

        @Test
        void shouldBeTrueIncomeIsEqualToMin(){
            var customer = CustomerFactory.build(5000.0);

            assertTrue(customer.isIncomeBetween(5000.0, 8000.0));
        }

        @Test
        void shouldBeTrueIncomeIsEqualToMax(){
            var customer = CustomerFactory.build(8000.0);

            assertTrue(customer.isIncomeBetween(5000.0, 8000.0));
        }

        @Test
        void shouldBeFalseIncomeIsNotBetween(){
            var customer = CustomerFactory.build(5000.0);

            assertFalse(customer.isIncomeBetween(3000.0, 4500.0));
        }
    }

    @Nested
    class isAgeLowerThan {
        @Test
        void shouldBeTrueAgeIsLowerThan(){
            var customer = CustomerFactory.build(25);

            assertTrue(customer.isAgeLowerThan(30));
        }

        @Test
        void shouldBeFalseAgeIsNotLowerThan(){
            var customer = CustomerFactory.build(25);

            assertFalse(customer.isAgeLowerThan(22));
        }

        @Test
        void shouldBeFalseAgeIsEqualToValue(){
            var customer = CustomerFactory.build(25);

            assertFalse(customer.isAgeLowerThan(25));
        }
    }

    @Nested
    class isFromLocation {
        @Test
        void shouldBeTrueWhenLocationIsTheSame(){
            var customer = CustomerFactory.build("SP");

            assertTrue(customer.isFromLocation("SP"));
        }

        @Test
        void shouldBeFalseWhenLocationIsNotTheSame(){
            var customer = CustomerFactory.build("SP");

            assertFalse(customer.isFromLocation("RJ"));
        }
    }
}