import java.util.*;

public class KeepTheChange {

    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        // Convert the set to a list and sort in descending order
        List<Integer> sortedCoins = new ArrayList<>(coins);
        sortedCoins.sort(Comparator.reverseOrder());

        List<Integer> change = new ArrayList<>();
        int remaining = amount;

        for (int coin : sortedCoins) {
            while (remaining >= coin) {
                change.add(coin);
                remaining -= coin;
            }
        }

        return change;
    }
}
