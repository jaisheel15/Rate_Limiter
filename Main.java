public class Main {

    public static void main(String[] args) throws InterruptedException {

        RateLimitConfig config = new RateLimitConfig(5, 10_000);

        RateLimiter limiter = RateLimiterFactory.createLimiter(
                RateLimiterFactory.Type.SLIDING_WINDOW,
                config);

        ExternalServiceCaller service = new ExternalServiceCaller(limiter);

        String tenant = "T1";

        // Simulate requests
        for (int i = 1; i <= 10; i++) {
            System.out.println("Request " + i);
            service.processRequest(tenant);
            Thread.sleep(1000); // 1 sec gap
        }
    }
}