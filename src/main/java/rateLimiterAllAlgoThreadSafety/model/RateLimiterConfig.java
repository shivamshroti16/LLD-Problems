package rateLimiterAllAlgoThreadSafety.model;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RateLimiterConfig {

    private final int maxRequests;
    private final int windowInSeconds;

}
