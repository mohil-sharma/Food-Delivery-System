package common;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Queue;
import java.util.Map;

public class MessageQueue {
    private static MessageQueue instance;
    private Map<String, Queue<Message>> queues;
    
    private MessageQueue() {
        queues = new ConcurrentHashMap<>();
    }
    
    public static synchronized MessageQueue getInstance() {
        if (instance == null) {
            instance = new MessageQueue();
        }
        return instance;
    }
    
    public void publish(Message message) {
        String receiver = message.getReceiver();
        queues.putIfAbsent(receiver, new ConcurrentLinkedQueue<>());
        queues.get(receiver).offer(message);
        System.out.println("📬 Message queued for " + receiver + ": " + message.getType());
    }
    
    public Message consume(String serviceName) {
        Queue<Message> queue = queues.get(serviceName);
        if (queue != null) {
            Message msg = queue.poll();
            if (msg != null) {
                System.out.println("📭 Message consumed by " + serviceName + ": " + msg.getType());
            }
            return msg;
        }
        return null;
    }
    
    public int getQueueSize(String serviceName) {
        Queue<Message> queue = queues.get(serviceName);
        return queue != null ? queue.size() : 0;
    }
}
