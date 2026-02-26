import java.util.*;

public class DNSCache {
    private static class DNSEntry {
        String ip;
        long expiryTime;

        DNSEntry(String ip, long ttlMillis) {
            this.ip = ip;
            this.expiryTime = System.currentTimeMillis() + ttlMillis;
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }

    private final LinkedHashMap<String, DNSEntry> cache =
            new LinkedHashMap<>(16, 0.75f, true) {
                protected boolean removeEldestEntry(Map.Entry<String, DNSEntry> eldest) {
                    return size() > 1000;
                }
            };

    public synchronized String resolve(String domain) {
        DNSEntry entry = cache.get(domain);
        if (entry != null && !entry.isExpired()) {
            return entry.ip;
        }
        String ip = "192.168.1." + new Random().nextInt(255);
        cache.put(domain, new DNSEntry(ip, 300000));
        return ip;
    }
}
