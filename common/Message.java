package common;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String messageId;
    private String type;
    private String sender;
    private String receiver;
    private Map<String, Object> payload;
    private long timestamp;
    
    public Message(String type, String sender, String receiver) {
        this.messageId = generateId();
        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        this.payload = new HashMap<>();
        this.timestamp = System.currentTimeMillis();
    }
    
    private String generateId() {
        return "MSG-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
    }
    
    public void addData(String key, Object value) {
        payload.put(key, value);
    }
    
    public Object getData(String key) {
        return payload.get(key);
    }
    
    // Getters and Setters
    public String getMessageId() { return messageId; }
    public String getType() { return type; }
    public String getSender() { return sender; }
    public String getReceiver() { return receiver; }
    public Map<String, Object> getPayload() { return payload; }
    public long getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return "Message{" +
                "id='" + messageId + '\'' +
                ", type='" + type + '\'' +
                ", from='" + sender + '\'' +
                ", to='" + receiver + '\'' +
                '}';
    }
}
