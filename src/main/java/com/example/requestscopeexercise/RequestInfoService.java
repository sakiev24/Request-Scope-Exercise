package com.example.requestscopeexercise;

import org.springframework.stereotype.Service;

@Service
public class RequestInfoService {

    private final RequestTrace requestTrace;

    public RequestInfoService(RequestTrace requestTrace) {
        this.requestTrace = requestTrace;
    }

    public String getServiceRequestInfo() {
        return "Service - " + requestTrace.getInfo();
    }

    public String demonstrateProxy() {
        // Call multiple times to show it's the same instance within one request
        String firstCall = requestTrace.getRequestId();
        String secondCall = requestTrace.getRequestId();

        return String.format("First call: %s, Second call: %s, Same: %s",
                firstCall, secondCall, firstCall.equals(secondCall));
    }
}