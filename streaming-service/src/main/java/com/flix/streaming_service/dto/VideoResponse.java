package com.flix.streaming_service.dto;


import org.springframework.core.io.InputStreamResource;

public record VideoResponse(InputStreamResource resource, String size, long length) {
}
