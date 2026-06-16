package korebit.dto;

public record Response(
        int statusCode,
        boolean successful,
        String message
) {}
