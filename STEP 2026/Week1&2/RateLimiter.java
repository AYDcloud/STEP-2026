import java.util.concurrent.*;

public class RateLimiter {
    static class TokenBucket {
        int tokens;
        long lastRefill;
        final int maxTokens;
        final int refillRate;

        TokenBucket(int maxTokens, int refillRate) {
            this.tokens = maxTokens;
            this.maxTokens = maxTokens;
            this.refillRate = refillRate;
            this.lastRefill = System.currentTimeMillis();
        }

        synchronized boolean allowRequest() {
            refill();
            if (tokens > 0) {
                tokens--;
                return true;
            }
            return false;
        }

        private void refill() {
            long now = System.currentTimeMillis();
            long tokensToAdd = (now - lastRefill) / 1000 * refillRate;
            if (tokensToAdd > 0) {
                tokens = (int) Math.min(maxTokens, tokens + tokensToAdd);
                lastRefill = now;
            }
        }
    }

    private final ConcurrentHashMap<String, TokenBucket> clients = new ConcurrentHashMap<>();

    public boolean checkRateLimit(String clientId) {
        clients.putIfAbsent(clientId, new TokenBucket(1000, 1000 / 3600));
        return clients.get(clientId).allowRequest();
    }
}
