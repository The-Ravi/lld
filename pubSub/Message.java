package lld.pubSub;

public class Message {
    private final String key;
    private final String payload;
    private final int partion;
    private final long offset;

    public Message(String key, String payload, int partion, long offset) {
        this.key = key;
        this.payload = payload;
        this.partion = partion;
        this.offset = offset;
    }

    public long getOffset() {
        return offset;
    }

    public int getPartion() {
        return partion;
    }

    public String getPayload() {
        return payload;
    }

    public String getKey() {
        return key;
    }
}
