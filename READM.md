Key Design Decisions
1. Strategy Pattern
Enables pluggable algorithms
No changes in business logic
2. Key-Based Limiting

Supports:

Tenant-level
User-level
API-level
Provider-level
3. Separation of Concerns
Business logic separated from rate limiting
Clean architecture
4. Fine-Grained Locking
Lock per key instead of global lock
Improves concurrency

Fixed Window Algorithm:

I t has a fixed time window (e.g., 1 minute) and counts requests within that window. Once the limit is reached, further requests are blocked until the next window starts.
Advantages:
Simple to implement
Easy to understand
Disadvantages:Can lead to burst traffic at the start of each window
Does not smooth out traffic spikes


Sliding Window Algorithm:
It divides the time into smaller intervals (e.g., 10 seconds) and counts requests in
each interval. The total count is the sum of requests in the current and previous intervals, providing a smoother rate limit.
Advantages:Smoother traffic handling
Reduces burst traffic
Disadvantages:More complex to implement
Requires more memory to store counts for multiple intervals