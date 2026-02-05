import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;
import java.util.stream.Collectors;

public class Solution {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        List<Integer> eventOddlist =
                new ArrayList<>(Arrays.asList(1, -1, 2, 4, 3, 6, 7, 8, 9));

        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(1);

        System.out.print(
            eventOddlist.stream()
                        .filter(n -> n % 2 != 0)
                        .collect(Collectors.toList())
        );
    }
}
