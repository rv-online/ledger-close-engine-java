
package app;

import java.util.List;
import java.util.Map;

public class LedgerCloseEngineTest {
    public static void main(String[] args) {
        LedgerCloseEngine engine = new LedgerCloseEngine();
        Map<String, Integer> summary = engine.summarize(List.of(
            new Item("a", 10, false),
            new Item("b", 25, true)
        ));
        assert summary.get("total") == 2;
        assert summary.get("escalated") == 1;
        assert summary.get("weighted") == 55;
    }
}
