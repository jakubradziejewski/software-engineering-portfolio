package put.io.testing.mocks;

import org.junit.jupiter.api.Test;
import put.io.students.fancylibrary.service.FancyService;

import java.net.ConnectException;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ExpenseManagerTest {

    @Test
    public void calculateTotal() {

        ExpenseRepository mockRepository = mock(ExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense expense1 = new Expense();
        expense1.setAmount(5);
        Expense expense2 = new Expense();
        expense2.setAmount(9);
        Expense expense3 = new Expense();
        expense3.setAmount(1);

        when(mockRepository.getExpenses()).thenReturn(Arrays.asList(expense1, expense2, expense3));

        ExpenseManager manager = new ExpenseManager(mockRepository, mockService);
        long total = manager.calculateTotal();
        assertEquals(15, total);
    }

    @Test
    public void calculateTotalForCategory() {
        ExpenseRepository mockRepository = mock(ExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense homeExpense = new Expense();
        homeExpense.setAmount(500);
        homeExpense.setCategory("Home");

        Expense carExpense = new Expense();
        carExpense.setAmount(300);
        carExpense.setCategory("Car");

        when(mockRepository.getExpensesByCategory(anyString())).thenReturn(Collections.emptyList());
        when(mockRepository.getExpensesByCategory("Home")).thenReturn(Arrays.asList(homeExpense));
        when(mockRepository.getExpensesByCategory("Car")).thenReturn(Arrays.asList(carExpense));
        ExpenseManager manager = new ExpenseManager(mockRepository, mockService);

        assertEquals(500, manager.calculateTotalForCategory("Home"));
        assertEquals(300, manager.calculateTotalForCategory("Car"));
        assertEquals(0, manager.calculateTotalForCategory("Food"));
        assertEquals(0, manager.calculateTotalForCategory("Sport"));
    }

    @Test
    public void testCalculateTotalInDollarsSuccess() throws ConnectException {
        ExpenseRepository mockRepository = mock(ExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense expense = new Expense();
        expense.setAmount(400);
        when(mockRepository.getExpenses()).thenReturn(Arrays.asList(expense));

        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD")))
                .thenAnswer(invocation -> {
                    Double amount = invocation.getArgument(0);
                    return amount / 4.0;
                });

        ExpenseManager manager = new ExpenseManager(mockRepository, mockService);
        long totalInDollars = manager.calculateTotalInDollars();

        assertEquals(100, totalInDollars);
    }

    @Test
    public void testCalculateTotalInDollarsWithException() throws ConnectException {
        ExpenseRepository mockRepository = mock(ExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense expense = new Expense();
        expense.setAmount(400);
        when(mockRepository.getExpenses()).thenReturn(Arrays.asList(expense));

        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD")))
                .thenThrow(new ConnectException("Connection failed"));

        ExpenseManager manager = new ExpenseManager(mockRepository, mockService);
        long totalInDollars = manager.calculateTotalInDollars();

        assertEquals(-1, totalInDollars);
    }
}
