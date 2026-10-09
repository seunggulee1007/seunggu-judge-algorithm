import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        List<Integer> arrs = Arrays.stream(br.readLine().split(" ")).map(Integer::parseInt).toList();
        int sum = arrs.get(1);
        List<Long> numbers = Arrays.stream(br.readLine().split(" ")).map(Long::parseLong).toList();
        Map<Long, Integer> count = new HashMap<>();
        long result = 0;
        for (int i = 0; i < numbers.size(); i++) {
            long num = numbers.get(i);
            result += count.getOrDefault(sum - num, 0);
            count.merge(num, 1, Integer::sum);
        }
        System.out.println(result);
    }
}
