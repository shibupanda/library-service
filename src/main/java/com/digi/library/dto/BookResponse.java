package com.digi.library.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO for sending Book information in API responses.
 * <p>
 * Author: Shibu Prasad Panda
 * Date: 2025-09-10
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Integer publishedYear;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
