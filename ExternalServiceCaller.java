public class ExternalServiceCaller {

    private final RateLimiter rateLimiter;

    public ExternalServiceCaller(RateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }

    public void processRequest(String tenantId) {

        boolean needsExternalCall = externalCall();

        if (!needsExternalCall) {
            System.out.println("No external call needed");
            return;
        }

        if (rateLimiter.allowRequest(tenantId)) {
            callExternalService(tenantId);
        } else {
            handleRateLimitExceeded(tenantId);
        }
    }

    private boolean externalCall() {
        return true;
    }

    private void callExternalService(String tenantId) {
        System.out.println("External API called for: " + tenantId);
    }

    private void handleRateLimitExceeded(String tenantId) {
        System.out.println("Rate limit exceeded for: " + tenantId);
    }
}