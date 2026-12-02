package hu.mik.pte.prog5.rest_demo.dto;

import hu.mik.pte.prog5.rest_demo.model.Book;

public record BookDto(Long id, String title, Integer publishedYear, Long authorId) {

    public static BookDto from(Book book) {
        return new BookDto(book.getId(), book.getTitle(), book.getPublishedYear(), book.getAuthor().getId());
    }
}
