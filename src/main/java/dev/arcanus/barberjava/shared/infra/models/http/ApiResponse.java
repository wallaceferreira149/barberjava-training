package dev.arcanus.barberjava.shared.infra.models.http;

public record ApiResponse<T>(
        String status,
        String message,
        T data,
        Object metadata
) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("success", "success", data, null);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>("error", message, null, null);
    }

    public static <T> ApiResponse<T> error(String message, Object metadata) {
        return new ApiResponse<>("error", message, null, metadata);
    }
}
