import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowRateLimiter implements RateLimiter {

    private final RateLimitConfig config;
    private final ConcurrentHashMap<String, Deque<Long>> store;

    public SlidingWindowRateLimiter(RateLimitConfig config) {
        this.config = config;
        this.store = new ConcurrentHashMap<>();
    }

    @Override
    public boolean allowRequest(String key) {
        long now = System.currentTimeMillis();

        store.putIfAbsent(key, new LinkedList<>());
        Deque<Long> queue = store.get(key);

        synchronized (queue) {
  
            while (!queue.isEmpty() &&
                    now - queue.peekFirst() > config.getWindowSizeInMillis()) {
                queue.pollFirst();
            }

            if (queue.size() < config.getMaxRequests()) {
                queue.addLast(now);
                return true;
            }

            return false;
        }
    }
}