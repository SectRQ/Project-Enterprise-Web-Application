package app.notifications;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;

@Component
public class NotificationDistributor extends TextWebSocketHandler {
    Map<String, Map<String, WebSocketSession>> sessionsByTopic = new HashMap<>();



    @Override
    public void handleTextMessage(WebSocketSession fromSession, TextMessage message) {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode;

        try {
            jsonNode = objectMapper.readTree(message.getPayload());
        } catch (Exception e) {
            System.out.printf("Invalid JSON message '%s' from %s. Error: %s%n", message.getPayload(), fromSession, e.getMessage());
            return;
        }

        JsonNode actionNode = jsonNode.get("action");
        JsonNode topicNode = jsonNode.get("topic");

        if (actionNode == null || topicNode == null) {
            System.out.printf("Invalid message '%s' from %s. Expected JSON format: {\"action\":\"<command>\", \"topic\":\"<topic>\"}%n", message.getPayload(), fromSession);
            return;
        }

        String action = actionNode.asText();
        String topic = topicNode.asText();

        switch (action) {
            case "notify":
                this.notify(topic, fromSession);
                break;
            case "subscribe":
                this.subscribe(topic, fromSession);
                break;
            case "unsubscribe":
                this.unsubscribe(topic, fromSession);
                break;
            default:
                System.out.printf("Unsupported message '%s' from %s%n", message.getPayload(), fromSession);
                break;
        }
    }



    private void subscribe(String topic, WebSocketSession session) {
        // subscribe the session for notifications about the given topic argument
        Map<String, WebSocketSession> sessionsMap = this.sessionsByTopic.get(topic);
        if (sessionsMap == null) {
            // add the first subscribing session for this topic
            this.sessionsByTopic.put(topic, new HashMap<>(Map.of(session.getId(), session)));
        } else {
            // add the session to the current map of sessions interested in this topic, if not done earlier
            sessionsMap.putIfAbsent(session.getId(), session);
        }
    }

    public void notify(String topic, WebSocketSession fromSession) {
        Map<String, WebSocketSession> sessionsMap = this.sessionsByTopic.get(topic);
        if (sessionsMap == null)
            return;

        TextMessage message = new TextMessage("notify " + topic);
        for (WebSocketSession session : sessionsMap.values()) {
            try {
                if (fromSession == null || !session.getId().equals(fromSession.getId()))
                    session.sendMessage(message);
            } catch (Exception e) {
                System.out.printf("Communication %s:'%s' on %s to %s", e.getClass().getName(), e.getMessage(), topic, session);
            }
        }
    }

    private void unsubscribe(String topic, WebSocketSession session) {
        // unsubscribe the session from the given topic in sessionsByTopic, if still subscribed
        // if no sessions are left with interest in the given topic, then remove the topic altogether from the subscription map
        Map<String, WebSocketSession> sessionsMap = this.sessionsByTopic.get(topic);
        if (sessionsMap != null) {
            sessionsMap.remove(session.getId());
            if (sessionsMap.isEmpty()) {
                this.sessionsByTopic.remove(topic);
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        // Clean up all topics the session was subscribed to
        for (Map<String, WebSocketSession> sessionsMap : sessionsByTopic.values()) {
            sessionsMap.remove(session.getId());
        }
        sessionsByTopic.values().removeIf(Map::isEmpty);
    }
}
