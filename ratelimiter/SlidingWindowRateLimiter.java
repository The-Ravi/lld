package lld.ratelimiter;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SlidingWindowRateLimiter{

        private final int maxRequests = 5;
        private final long windowSize = 10000;

        private final ConcurrentHashMap<String, Deque<Long>> userRequests = new ConcurrentHashMap<>();

        AtomicBoolean allowed = new AtomicBoolean(false);

        public boolean isAllowed(String userId){

            long currentTime = System.nanoTime();
            long windowStart = currentTime - windowSize;

            userRequests.compute(userId,(key, timestamp) ->{

                if(timestamp == null){
                    timestamp = new ArrayDeque<>();
                }

                //remove expired timestamp 
                while(!timestamp.isEmpty() && timestamp.peekFirst() <= windowStart) timestamp.pollFirst();

                if(timestamp.size() < maxRequests){
                    timestamp.addLast(currentTime);
                    allowed.set(true);
                }else{
                    allowed.set(false);
                }
                return timestamp;
            });

            return allowed.get();


        }



}