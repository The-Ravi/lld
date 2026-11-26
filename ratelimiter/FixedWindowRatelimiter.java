package lld.ratelimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class FixedWindowRatelimiter{
    private final long maxRequests = 10;
    private final long windowSize = 1000;

    private final Map<String, UserData> userRequests = new ConcurrentHashMap<>();

    public boolean isAllowed(String userId){

        long currentTime = System.currentTimeMillis();

        AtomicBoolean allowed = new AtomicBoolean(false);

        userRequests.compute(userId, (key, user) ->{
                //first time user
                if(user == null){
                    allowed.set(true);
                    return new UserData(currentTime, 1);
                }

                //if window is expired
                if(currentTime - user.windowStart >= windowSize){
                    allowed.set(true);
                    user.windowStart = currentTime;
                    user.count = 1;
                    return user;
                }

                //if request count < maxrequest
                if(user.count < maxRequests){
                    user.count++;
                    allowed.set(true);
                    return user;
                }
                allowed.set(false);
                return user;
        });

        return allowed.get();

    }

    static class UserData{
        long windowStart;
        long count;

        UserData(long windowStart, long count){
            this.count = count;
            this.windowStart = windowStart;
        }
        
    }
}