package com.lld.library;

import java.util.List;
import java.util.NoSuchElementException;

public class ReverseLibraryIterator implements Iterator<Book> {

    private final List<Book> books;
    private int pos;

    public ReverseLibraryIterator(List<Book> books) {
        this.books = books;
        this.pos = books.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return pos >= 0;
    }

    @Override
    public Book next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return books.get(pos--);
    }
}
