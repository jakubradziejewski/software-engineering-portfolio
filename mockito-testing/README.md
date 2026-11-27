# Mockito Testing

Expense-management examples demonstrate Mockito stubbing and interaction/order verification, with a small database test double.

## Question 2.1. 

By default, Mockito verifies that method calls happened but not their order. To check that the methods were called in the correct sequence (e.g., connect → query → close), Mockito provides the InOrder object, which ensures proper execution in right order.

## Question 5.1

Yes. In Mockito, when multiple expectations match the same method call, the last matching expectation wins. A correct order when matching methods overlap is to start with the most general ones and finish with the most specific ones.
In this case specific categories are put after general anyString matching:
```
    when(mockRepository.getExpensesByCategory(anyString())).thenReturn(Collections.emptyList());
    when(mockRepository.getExpensesByCategory("Home")).thenReturn(Arrays.asList(homeExpense));
    when(mockRepository.getExpensesByCategory("Car")).thenReturn(Arrays.asList(carExpense));
```
In other order, specific categories e. g. Home would be matched like anyString()
       
