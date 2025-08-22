package com.interbanking.companies.adapter.web.dto;

import lombok.Builder; import lombok.Data;
import java.time.OffsetDateTime;


@Data @Builder
public class ErrorResponse {
    private String message;
    private OffsetDateTime timestamp;
    private String path;
}
