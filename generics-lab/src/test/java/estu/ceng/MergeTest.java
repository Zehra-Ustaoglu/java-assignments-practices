package estu.ceng;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MergeTest {
    @Test void merge_Integers() {
        List<Integer> a = Arrays.asList(1,3,5);
        List<Integer> b = Arrays.asList(2,4,6,7);
        List<Integer> merged = Lists.merge(a, b);
        assertEquals(Arrays.asList(1,2,3,4,5,6,7), merged);
    }

    static final class Person implements Comparable<Person> {
        final String name; final int age;
        Person(String n, int a){ name=n; age=a; }
        @Override public int compareTo(Person o){ return Integer.compare(age, o.age); }
        @Override public String toString(){ return name + "(" + age + ")"; }
    }

    @Test void merge_CustomType() {
        List<Person> x = Arrays.asList(new Person("A",18), new Person("B",25));
        List<Person> y = Arrays.asList(new Person("C",20), new Person("D",30));
        List<Person> merged = Lists.merge(x, y);
        assertEquals(4, merged.size());
        assertEquals("A(18)", merged.get(0).toString());
        assertEquals("D(30)", merged.get(3).toString());
    }
}
