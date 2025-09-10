package com.digi.library.repository;

import com.digi.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository to provide CRUD operations and pagination support.
 * <p>
 * Author: Shibu Prasad Panda
 * Date: 2025-09-10
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
