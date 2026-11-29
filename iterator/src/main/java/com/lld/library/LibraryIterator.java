package com.lld.library;

import java.util.List;
import java.util.NoSuchElementException;

public class LibraryIterator implements Iterator<Book> {

    private final List<Book> books;
    private int pos = 0;

    public LibraryIterator(List<Book> books) {
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return pos < books.size();    
    }

    @Override
    public Book next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return books.get(pos++);
    }
}
