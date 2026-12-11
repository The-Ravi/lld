package lld.pubSub;

import java.util.List;

public class PubSubMain {
    public static void main(String[] args) {
        Broker broker = new Broker();
        broker.createTopic("orders", 3);

        // Group "billing" has 2 consumers (share the work); group "email" has 1 (sees everything)
        Consumer billing1 = broker.subscribe("orders", "billing", "billing-1");
        Consumer billing2 = broker.subscribe("orders", "billing", "billing-2");
        Consumer email1   = broker.subscribe("orders", "email", "email-1");

        broker.publish("orders", "user1", "order-1");   // "user1" → partition 1
        broker.publish("orders", "user2", "order-2");   // "user2" → partition 2
        broker.publish("orders", "user3", "order-3");   // "user3" → partition 0
        broker.publish("orders", "user1", "order-4");   // same key → same partition, in order

        drain(billing1);
        drain(billing2);
        drain(email1);

        // At-least-once demo: crash before commit → the message is delivered again
        broker.publish("orders", "user1", "order-5");
        List<Message> batch = billing2.poll(10);
        System.out.println("billing-2 polled " + batch.get(0).getPayload() + " but crashed before commit");
        drain(billing2);    // same message arrives again
    }

    private static void drain(Consumer c) {
        for (Message m : c.poll(10)) {
            System.out.println(c.getId() + " <- P" + m.getPartion() + "@" + m.getOffset() + " " + m.getPayload());
            c.commit(m);
        }
    }
}
