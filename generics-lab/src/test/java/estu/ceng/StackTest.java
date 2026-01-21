package estu.ceng;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class StackTest {
    @Test void pushPeekPop_Work() {
        Stack<Integer> s = new Stack<>();
        assertTrue(s.isEmpty());
        s.push(10); s.push(20);
        assertEquals(20, s.peek());
        assertEquals(2, s.size());
        assertEquals(20, s.pop());
        assertEquals(1, s.size());
        assertEquals(10, s.pop());
        assertTrue(s.isEmpty());
    }

    @Test void empty_Throws() {
        Stack<String> s = new Stack<>();
        assertThrows(NoSuchElementException.class, s::pop);
        assertThrows(NoSuchElementException.class, s::peek);
    }
}
