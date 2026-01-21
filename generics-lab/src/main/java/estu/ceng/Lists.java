package estu.ceng;

import java.util.ArrayList;
import java.util.List;

public final class Lists {
    public static <T extends Comparable<? super T>>
    List<T> merge(List<? extends T> left, List<? extends T> right) {
        List<T> out = new ArrayList<>(left.size() + right.size());
        int i = 0, j = 0;
        while (i < left.size() && j < right.size()) {
            T a = left.get(i), b = right.get(j);
            if (a.compareTo(b) <= 0) { out.add(a); i++; }
            else { out.add(b); j++; }
        }
        while (i < left.size()) out.add(left.get(i++));
        while (j < right.size()) out.add(right.get(j++));
        return out;
    }

    public static <T extends Comparable<? super T>>
    void mergeInto(List<? extends T> left, List<? extends T> right, List<? super T> dest) {
        dest.clear();
        for (T x : merge(left, right)) dest.add(x);
    }

    private Lists() {}
}
