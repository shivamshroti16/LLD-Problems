package rateLimiterAllAlgoThreadSafety.limiter;

import rateLimiterAllAlgoThreadSafety.enums.RateLimiterType;
import rateLimiterAllAlgoThreadSafety.model.RateLimiterConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TokenBucketRateLimiter extends Limiter{

    private final Map<String, Integer> tokens = new ConcurrentHashMap<>();
    private final Map<String, Long> lastRefillTime = new HashMap<>();

    public TokenBucketRateLimiter(RateLimiterConfig config){
        super(RateLimiterType.TOKEN_BUCKET,config);
    }

    @Override
    public boolean allowRequest(String userId){
        AtomicBoolean allowed = new AtomicBoolean(false);
        long now = System.currentTimeMillis();

        tokens.compute(userId,(id,availableTokens)->{
            int currentTokens = refillTokens(userId,now);

            if(currentTokens>0){
                allowed.set(true);
                return currentTokens - 1;
            }else{
                return currentTokens;
            }

        });

        return allowed.get();
    }

    private Integer refillTokens(String userId, long now){
        double refillRate = (double) rateLimiterConfig.getWindowInSeconds()/rateLimiterConfig.getMaxRequests();

        long lastRefill = lastRefillTime.getOrDefault(userId,now);
        long elapsedSeconds = (now - lastRefill)/1000;
        int refillTokens = (int) (elapsedSeconds/refillRate);

        int currentTokens = tokens.getOrDefault(userId,rateLimiterConfig.getMaxRequests());

        currentTokens = Math.min(rateLimiterConfig.getMaxRequests(),currentTokens+refillTokens);
        if(refillTokens>0) lastRefillTime.put(userId,now);
        return currentTokens;

    }


}
