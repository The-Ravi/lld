package lld.pubSub;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Broker {
    public final Map<String, Topic> topics = new ConcurrentHashMap<>();
    public final Map<String, ConsumerGroup> groups = new ConcurrentHashMap<>();

    public void createTopic(String name, int partitions){
        if(topics.putIfAbsent(name, new Topic(name, partitions)) != null){
            throw new IllegalStateException("Topic exists : " +  name);
        }
    }

    public void publish(String topic, String key, String payload){
        getTopic(topic).publish(key, payload);
    }

    public Consumer subscribe(String topic, String groupId, String consumerId){
        Topic t = getTopic(topic);
        ConsumerGroup g = groups.computeIfAbsent(topic + ":" + groupId,
                k -> new ConsumerGroup(groupId, t));
        return g.join(consumerId);
    }

    public Topic getTopic(String name){
        Topic topic = topics.get(name);
        if(topic == null) throw  new IllegalStateException("No such topic : "+  name);
        return topic;
    }
}
