package put.io.testing.mocks;

import put.io.students.fancylibrary.database.IFancyDatabase;

import java.util.Collections;
import java.util.List;

public class MyDatabase implements IFancyDatabase {
    @Override
    public List<Expense> queryAll() {
        return Collections.emptyList();
    }

    @Override
    public void connect() {
    }

    @Override
    public void close() {
    }

    @Override
    public void persist(Object entity) {
    }
}