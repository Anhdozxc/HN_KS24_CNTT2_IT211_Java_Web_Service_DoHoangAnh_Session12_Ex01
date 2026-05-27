package com.example.bai1.service.impl;

import com.example.bai1.exception.ResourceNotFoundException;
import com.example.bai1.model.Book;
import com.example.bai1.repository.BookRepository;
import com.example.bai1.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAll() {
        // Trả về toàn bộ danh sách sách trong DB.
        return bookRepository.findAll();
    }

    @Override
    public Book findById(Long id) {
        // Nếu không tìm thấy id thì ném ra lỗi 404.
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay sach voi id = " + id));
    }

    @Override
    public Book create(Book book) {
        // Tạo mới: id được DB tự sinh.
        book.setId(null);
        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, Book book) {
        // Bắt buộc tồn tại sách trước khi cập nhật.
        Book existingBook = findById(id);
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPrice(book.getPrice());
        return bookRepository.save(existingBook);
    }

    @Override
    public void delete(Long id) {
        // Kiểm tra tồn tại trước khi xóa để đảm bảo trả về 404 đúng yêu cầu.
        Book existingBook = findById(id);
        bookRepository.delete(existingBook);
    }
}


