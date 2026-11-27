package put.io.testing.junit;


import org.junit.jupiter.api.Test;

public class FailureOrErrorTest {
    @Test
    void test1() {
        // Failure
        assert false;
    }
    @Test
    void test2() {
        // Error
        throw new RuntimeException();
    }

    @Test
    void test3() {
        // Everything that can be thrown
        try {
            assert false;
        } catch (Throwable e) {
            e.printStackTrace();
            System.out.println("Object type: " + e.getClass().getName());
        }
    }
}
