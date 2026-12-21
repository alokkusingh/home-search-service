package com.alok.home.search.audit;

public record AuditEventRequest(
        String actor,
        String category,
        String source,
        String action,
        String httpMethod,
        String requestPath,
        String outcome,
        Integer statusCode
) {
}