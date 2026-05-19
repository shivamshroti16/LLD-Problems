package rateLimiterAllAlgoThreadSafety.limiter;

import lombok.AllArgsConstructor;
import rateLimiterAllAlgoThreadSafety.enums.RateLimiterType;
import rateLimiterAllAlgoThreadSafety.model.RateLimiterConfig;

@AllArgsConstructor
public abstract class Limiter {

    public final RateLimiterType rateLimiterType;
    public final RateLimiterConfig rateLimiterConfig;

    public abstract boolean allowRequest(String userId);



}
