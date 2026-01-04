package HashTable;

import java.util.*;
import java.util.stream.Collectors;

public class SymmetricPoints {
    public static boolean solve(List<List<Integer>> lst) {
        HashSet<List<Integer>> set = (HashSet<List<Integer>>) lst.stream()
                .collect(Collectors.toSet());
        Integer mn = lst.stream()
                .min((x, z) -> x.get(0) - z.get(0))
                .orElseThrow()
                .get(0);
        Integer mx = lst.stream()
                .max((x, z) -> x.get(0) - z.get(0))
                .orElseThrow()
                .get(0);
        System.out.println(mn + " " + mx);
//        set.forEach((x) -> {
//            if (set.contains(List.of(x.get(0) )))
//        });
        return false;
    }

    public static void main(String[] args) {
        List<List<Integer>> lst = new LinkedList<List<Integer>> (List.of(
                List.of(1, 1),
                List.of(1, 1),
                List.of(2, 5),
                List.of(6, 4)
        ));
        System.out.println(lst);
        Set<List<Integer>> map = lst.stream()
                .collect(Collectors.toSet(
                ));
        System.out.println(map);

    }
}
