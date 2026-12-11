package lld.pubSub;

import java.util.ArrayList;
import java.util.List;

public class Consumer {
    private final String id;
    private final ConsumerGroup group;
    private  volatile List<Integer> asigned = List.of();

    public Consumer(String id, ConsumerGroup group){
        this.id = id;
        this.group = group;
    }

    public void setAssignment(List<Integer> partitions ){this.asigned = List.copyOf(partitions);}

    // Reads from the committed offset. Does NOT advance it.
    public List<Message> poll(int maxPerPartion){
        List<Message> out = new ArrayList<>();
        for(int p : asigned){
            out.addAll(group.getTopic().getPartitions(p).read(group.committedOffset(p),maxPerPartion));
        }
        return out;
    }


    // Call after the message has been processed
    public void commit(Message m){
        group.commit(m.getPartion(), m.getOffset() + 1);
    }

    public String getId(){return id;}
}
