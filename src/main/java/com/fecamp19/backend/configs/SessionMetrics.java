package com.fecamp19.backend.configs;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class SessionMetrics implements HttpSessionListener {

    private final AtomicInteger activeSessions = new AtomicInteger(0);
    private final AtomicInteger maxSessions = new AtomicInteger(0);
    private final Counter sessionsCreated;

    public SessionMetrics(MeterRegistry registry) {
        Gauge.builder("app.sessions.active", activeSessions, AtomicInteger::get)
                .description("Currently active user sessions")
                .register(registry);
        Gauge.builder("app.sessions.max", maxSessions, AtomicInteger::get)
                .description("Max concurrent sessions since last restart")
                .register(registry);
        sessionsCreated = Counter.builder("app.sessions.created")
                .description("Total sessions created")
                .register(registry);
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        int current = activeSessions.incrementAndGet();
        maxSessions.updateAndGet(prev -> Math.max(prev, current));
        sessionsCreated.increment();
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        activeSessions.decrementAndGet();
    }
}
