package com.digi.library.service;

import com.digi.library.dto.BookRequest;
import com.digi.library.dto.BookResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service interface for Book operations.
 * <p>
 * Author: Shibu Prasad Panda
 * Date: 2025-09-10
 */
public interface BookService {

    /**
     * Get all books with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of BookResponse
     */
    Page<BookResponse> getAllBooks(Pageable pageable);

    /**
     * Get a book by ID.
     *
     * @param id book ID
     * @return BookResponse
     */
    BookResponse getBookById(Long id);

    /**
     * Create a new book.
     *
     * @param bookRequest request payload
     * @return created BookResponse
     */
    BookResponse createBook(BookRequest bookRequest);

    /**
     * Update an existing book.
     *
     * @param id book ID
     * @param bookRequest request payload
     * @return updated BookResponse
     */
    BookResponse updateBook(Long id, BookRequest bookRequest);

    /**
     * Delete a book by ID.
     *
     * @param id book ID
     */
    void deleteBook(Long id);
}
