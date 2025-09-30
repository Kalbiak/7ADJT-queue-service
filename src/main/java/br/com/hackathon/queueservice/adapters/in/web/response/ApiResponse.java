package br.com.hackathon.queueservice.adapters.in.web.response;

public record ApiResponse<T>(String message, T data) {
}
