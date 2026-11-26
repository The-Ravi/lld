package lld.ratelimiter;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TokenBucketRateLimiter{

    private double capacity;
    private double refillRate;

    private final ConcurrentHashMap<String, Bucket> map = new ConcurrentHashMap<>();

    public boolean isAllowed(String userId){
        long currentTime = System.nanoTime();
        AtomicBoolean allowed = new AtomicBoolean(false);

        map.compute(userId, (key, bucket)->{
            if(bucket == null){
                bucket = new Bucket(capacity, refillRate);
            }

            double elapsedTime = (currentTime - bucket.lastRefillTime)/10000000.0;

            //new generated tokens in this elapsed time
            double newTokens = elapsedTime * refillRate;

            //refill the bucket
            bucket.tokens = Math.min(capacity, bucket.tokens + newTokens);

            //update last refill timestamp of bucket
            bucket.lastRefillTime = currentTime;

            if(bucket.tokens > 0){
                allowed.set(true);
                bucket.tokens --;
            }else{
                allowed.set(false);
            }
            return bucket;
        });
        return allowed.get();

    }


    static class Bucket{
        double tokens;
        double lastRefillTime;

        Bucket(double tokens, double lastRefillTime){
            this.tokens = tokens;
            this.lastRefillTime = lastRefillTime;
        }


    }


}