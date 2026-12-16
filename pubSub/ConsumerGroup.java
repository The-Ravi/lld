package lld.pubSub;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConsumerGroup {
    private final String groupId;
    private final Topic topic;
    private final Map<Integer, Long> commited = new ConcurrentHashMap<>();
    private final List<Consumer> members = new ArrayList<>();

    public ConsumerGroup(String groupId, Topic topic){
        this.groupId = groupId;
        this.topic = topic;
    }

    //join //leave //rebalance

    public synchronized Consumer join(String consumerId){
        Consumer c = new Consumer(consumerId, this);
        members.add(c);
        rebalance();
        return c;
    }

    public synchronized void leave(Consumer c){
        members.remove(c);
        rebalance();
    }

    public synchronized void rebalance(){
        int n = members.size();
        for(int i = 0; i < n; i++){
            List<Integer> mine = new ArrayList<>();
            for(int p = i; p < topic.getPartitionCount(); p+=n){
                    mine.add(p);
            }
            members.get(i).setAssignment(mine);
        }
    }

    public long committedOffset(int partiton){return commited.getOrDefault(partiton, 0L);}

    public Topic getTopic() {return topic;}

    public void commit(int partition, long nextOffset){
        commited.merge(partition,nextOffset, Math :: max);
    }

}
