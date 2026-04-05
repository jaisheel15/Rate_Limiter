public class RateLimiterFactory {

    public enum Type {
        FIXED_WINDOW,
        SLIDING_WINDOW
    }

    public static RateLimiter createLimiter(Type type, RateLimitConfig config) {
        switch (type) {
            case FIXED_WINDOW:
                return new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW:
                return new SlidingWindowRateLimiter(config);
            default:
                throw new IllegalArgumentException("Unsupported type");
        }
    }
}