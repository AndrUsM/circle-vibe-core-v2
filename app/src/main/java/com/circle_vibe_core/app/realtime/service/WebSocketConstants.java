package com.circle_vibe_core.app.realtime.service;

public final class WebSocketConstants {

    private WebSocketConstants() {
        throw new UnsupportedOperationException("Utility class");
    }

    // STOMP destinations
    public static final String APPLICATION_PREFIX = "/app";
    public static final String USER_PREFIX = "/user";
    public static final String TOPIC_PREFIX = "/topic";
    public static final String QUEUE_PREFIX = "/queue";

    // WebSocket endpoint
    public static final String WEBSOCKET_ENDPOINT = "/ws";

    // Event destinations
    public static final String USER_EVENTS = QUEUE_PREFIX + "/events";

    // RabbitMQ / ActiveMQ STOMP relay
    public static final String RELAY_HOST = "localhost";
    public static final int RELAY_PORT = 61613;
    public static final String RELAY_LOGIN = "guest";
    public static final String RELAY_PASSCODE = "guest";

    // CORS
    public static final String ALLOWED_ORIGIN_PATTERN = "*";
}