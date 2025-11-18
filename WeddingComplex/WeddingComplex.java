import java.util.*;

public class WeddingComplex {

    public static Map<String, String> createBestCouple(
            Map<String, List<String>> first,
            Map<String, List<String>> second) {

        // Free proposers (first map)
        Queue<String> free = new LinkedList<>(first.keySet());

        // Current engagements
        Map<String, String> engagedTo = new HashMap<>(); // woman -> man
        Map<String, String> result = new HashMap<>();    // man -> woman

        // Create quick rankings for women
        Map<String, Map<String, Integer>> rank = new HashMap<>();

        for (String woman : second.keySet()) {
            Map<String, Integer> r = new HashMap<>();
            List<String> prefs = second.get(woman);
            for (int i = 0; i < prefs.size(); i++) {
                r.put(prefs.get(i), i);
            }
            rank.put(woman, r);
        }

        // Proposal state: which index each man proposes next
        Map<String, Integer> nextProposalIndex = new HashMap<>();
        for (String man : first.keySet()) {
            nextProposalIndex.put(man, 0);
        }

        // Gale–Shapley
        while (!free.isEmpty()) {
            String man = free.poll();
            List<String> preferences = first.get(man);

            // Next woman to propose to
            int i = nextProposalIndex.get(man);
            String woman = preferences.get(i);
            nextProposalIndex.put(man, i + 1);

            if (!engagedTo.containsKey(woman)) {
                // She is free → accept
                engagedTo.put(woman, man);
                result.put(man, woman);
            } else {
                // She is engaged → check preference
                String current = engagedTo.get(woman);

                // If she prefers the new man
                if (rank.get(woman).get(man) < rank.get(woman).get(current)) {
                    // Break engagement with current
                    free.add(current);

                    // Engage with new man
                    engagedTo.put(woman, man);
                    result.put(man, woman);
                } else {
                    // She keeps current partner
                    free.add(man); // man stays free
                }
            }
        }

        return result;
    }
}
