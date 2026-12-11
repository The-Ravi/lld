package lld.pubSub;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Topic {
    private final String name;
    private Partition [] partitions;
    private final AtomicInteger roundRobin = new AtomicInteger();

    public Topic(String name, int partitionCounts) {
        this.name = name;
        this.partitions = new Partition[partitionCounts];
        for(int i = 0; i < partitionCounts; i ++) partitions[i] = new Partition(i);
    }

    public void publish(String key, String payload){
        int p = (key == null)?Math.floorMod(roundRobin.incrementAndGet(), partitions.length)
                :Math.floorMod(key.hashCode(), partitions.length);
        partitions[p].append(key, payload);
    }

    public String getName() {
        return name;
    }

    public Partition getPartitions(int partition) {
        return partitions[partition];
    }

    public int getPartitionCount(){
        return partitions.length;
    }

    public AtomicInteger getRoundRobin() {
        return roundRobin;
    }
}
