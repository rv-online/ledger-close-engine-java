
package app;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

record Item(String id, int score, boolean escalated) {}

public class LedgerCloseEngine {
    public Map<String, Integer> summarize(List<Item> items) {
        Map<String, Integer> summary = new HashMap<>();
        int total = items.size();
        int escalated = 0;
        int weighted = 0;
        for (Item item : items) {
            if (item.escalated()) escalated++;
            weighted += item.score() + (item.escalated() ? 20 : 0);
        }
        summary.put("total", total);
        summary.put("escalated", escalated);
        summary.put("weighted", weighted);
        return summary;
    }
}
