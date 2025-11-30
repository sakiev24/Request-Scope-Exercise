package com.example.requestscopeexercise;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST,
        proxyMode = ScopedProxyMode.TARGET_CLASS)
public class RequestTrace {
    private final String requestId;
    private final long creationTime;

    public RequestTrace() {
        this.requestId = UUID.randomUUID().toString();
        this.creationTime = System.currentTimeMillis();
        System.out.println("🔥 RequestTrace created: " + requestId);
    }

    public String getRequestId() {
        return requestId;
    }

    public long getCreationTime() {
        return creationTime;
    }

    public String getInfo() {
        return String.format("Request ID: %s | Created: %d", requestId, creationTime);
    }
}