package com.example.requestscopeexercise;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnhancedRequestScopeController {

    private final RequestTrace requestTrace;
    private final RequestInfoService requestInfoService;

    public EnhancedRequestScopeController(RequestTrace requestTrace, RequestInfoService requestInfoService) {
        this.requestTrace = requestTrace;
        this.requestInfoService = requestInfoService;
    }

    @GetMapping("/request-id")
    public String getRequestId() {
        return "Request ID: " + requestTrace.getRequestId();
    }

    @GetMapping("/request-info")
    public String getRequestInfo() {
        return "Controller - " + requestTrace.getInfo() +
                "\n" + requestInfoService.getServiceRequestInfo();
    }

    @GetMapping("/proxy-demo")
    public String demonstrateProxy() {
        return requestInfoService.demonstrateProxy();
    }

    @GetMapping("/multiple-calls")
    public String multipleCalls() {
        StringBuilder result = new StringBuilder();
        result.append("Multiple calls within same request:\n");

        for (int i = 1; i <= 3; i++) {
            result.append(String.format("Call %d: %s\n", i, requestTrace.getRequestId()));
        }

        result.append("\nFrom Service: " + requestInfoService.demonstrateProxy());
        return result.toString();
    }

    @GetMapping("/test")
    public String test() {
        return "Request Scope Application is running!\n" +
                "Endpoints: /request-id, /request-info, /proxy-demo, /multiple-calls";
    }
}