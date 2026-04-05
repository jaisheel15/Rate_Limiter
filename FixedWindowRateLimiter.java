import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowRateLimiter implements RateLimiter {

    private final RateLimitConfig config;
    private final ConcurrentHashMap<String, Window> store;

    public FixedWindowRateLimiter(RateLimitConfig config) {
        this.config = config;
        this.store = new ConcurrentHashMap<>();
    }

    @Override
    public boolean allowRequest(String key) {
        long currentTime = System.currentTimeMillis();
        long windowStart = (currentTime / config.getWindowSizeInMillis())
                * config.getWindowSizeInMillis();

        store.putIfAbsent(key, new Window(windowStart, 0));
        Window window = store.get(key);

        synchronized (window) {
            if (window.startTime != windowStart) {
                window.startTime = windowStart;
                window.count = 0;
            }

            if (window.count < config.getMaxRequests()) {
                window.count++;
                return true;
            }

            return false;
        }
    }

    static class Window {
        long startTime;

        int count;

        Window(long startTime, int count) {
            this.startTime = startTime;
            this.count = count;
        }
    }
}