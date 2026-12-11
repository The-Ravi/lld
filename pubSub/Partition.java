package lld.pubSub;

import java.util.ArrayList;
import java.util.List;

public class Partition {

    private final int id;
    private final List<Message> log = new ArrayList<>();

    public Partition(int id) {
        this.id = id;
    }

    // Each partition has its own lock, so different partitions run in parallel
    public synchronized long append(String key, String payload){
        long offset = log.size();
        log.add(new Message(key, payload, id, offset));
        return  offset;
    }

    public synchronized List<Message> read(long fromOffset, int max){
        if(fromOffset > log.size()) return List.of();
        int to = (int) Math.min(log.size(), fromOffset + max);
        return new ArrayList<>(log.subList((int) fromOffset, to));
    }

    public int getId(){return this.id;}
}
