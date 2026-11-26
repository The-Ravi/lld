package lld.lruCache;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LruCache <K,V>{

    private class Node{
        K key;
        V value;
        Node prev, next;

        Node(K key, V value){
            this.key = key;
            this.value = value;
        }

    }

    private final int capacity;
    private final Map<K, Node> map = new HashMap<>();
    private final Node head = new Node(null, null);
    private final Node tail = new Node(null, null);
    private final ReentrantLock lock = new ReentrantLock();

    LruCache(int capacity){
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public V get(K key){
        try{
            lock.lock();
            Node node = map.get(key);
            if(node == null) return null;
            moveToFront(node);
            return node.value;
        }finally {
            lock.unlock();
        }
    }

    public void put(K key, V value){
        try{
            lock.lock();
            Node node = map.get(key);
            if(node != null){
                //update;
                node.value = value;
                moveToFront(node);
                return;
            }
            if(map.size() == capacity){
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            addTofront(newNode);
            map.put(key, newNode);
        }finally {
            lock.unlock();
        }

    }

    private void moveToFront(Node node){
        remove(node);
        addTofront(node);
    }

    private void addTofront(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

}
