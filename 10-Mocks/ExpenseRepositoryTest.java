package put.io.testing.mocks;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import put.io.students.fancylibrary.database.IFancyDatabase;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class ExpenseRepositoryTest {

    @Test
    void loadExpensesMyDatabase() {
        MyDatabase mockDatabase = new MyDatabase();
        ExpenseRepository repository = new ExpenseRepository(mockDatabase);
        repository.loadExpenses();
        assertTrue(repository.getExpenses().isEmpty());
    }

    @Test
    void loadExpenses() {
        IFancyDatabase mockDatabase = mock(IFancyDatabase.class);
        when(mockDatabase.<Expense>queryAll()).thenReturn(Collections.emptyList());

        ExpenseRepository expenseRepository = new ExpenseRepository(mockDatabase);
        expenseRepository.loadExpenses();

        InOrder inOrder = inOrder(mockDatabase);
        inOrder.verify(mockDatabase).connect();
        inOrder.verify(mockDatabase).queryAll();
        inOrder.verify(mockDatabase).close();

        assertTrue(expenseRepository.getExpenses().isEmpty());
    }

    @Test
    void saveExpenses() {
        IFancyDatabase mockDatabase = mock(IFancyDatabase.class);

        ExpenseRepository repository = new ExpenseRepository(mockDatabase);
        for (int i = 0; i < 5; i++) {
            Expense expense = new Expense();
            expense.setTitle("Expense " + i);
            expense.setAmount(25 + i);
            repository.addExpense(expense);
        }

        repository.saveExpenses();
        InOrder inOrder = inOrder(mockDatabase);
        inOrder.verify(mockDatabase).connect();
        inOrder.verify(mockDatabase, times(5)).persist(any(Expense.class));
        inOrder.verify(mockDatabase).close();

    }
}
