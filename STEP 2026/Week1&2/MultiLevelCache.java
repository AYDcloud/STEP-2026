import java.util.*;

public class MultiLevelCache {
    private final int L1_CAPACITY = 10000;

    private final LinkedHashMap<String, String> l1Cache =
            new LinkedHashMap<>(16, 0.75f, true) {
                protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                    return size() > L1_CAPACITY;
                }
            };

    private final Map<String, String> l2Cache = new HashMap<>();
}
