package put.io.testing.audiobooks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AudiobookPriceCalculatorTest {

    @Test
    void calculate_Subscriber() {
        Customer customer = new Customer("Jack", Customer.LoyaltyLevel.STANDARD, true);
        Audiobook audiobook = new Audiobook("Audiobook 1", 100.0);
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();

        double price = calculator.calculate(customer, audiobook);

        assertEquals(0.0, price);
    }

    @Test
    void calculate_Silver() {
        Customer customer = new Customer("Chris", Customer.LoyaltyLevel.SILVER, false);
        Audiobook audiobook = new Audiobook("Audiobook 2", 100.0);
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();

        double price = calculator.calculate(customer, audiobook);

        assertEquals(90.0, price);
    }

    @Test
    void calculate_Gold() {
        Customer customer = new Customer("Marc", Customer.LoyaltyLevel.GOLD, false);
        Audiobook audiobook = new Audiobook("Audiobook 3", 100.0);
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();

        double price = calculator.calculate(customer, audiobook);

        assertEquals(80.0, price);
    }

    @Test
    void calculate_Standard() {
        Customer customer = new Customer("Bob", Customer.LoyaltyLevel.STANDARD, false);
        Audiobook audiobook = new Audiobook("Audiobook 4", 100.0);
        AudiobookPriceCalculator calculator = new AudiobookPriceCalculator();

        double price = calculator.calculate(customer, audiobook);

        assertEquals(100.0, price);
    }
}