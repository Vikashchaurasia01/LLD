package com.lld.library;

import java.util.List;

public class LibraryIteratorDemo {
    public static void main(String[] args) {
        System.out.println("\n###### Iterator Design Pattern ######");

        // Create Library
        Library library = getLibrary();

        // Forward iteration
        Iterator<Book> iterator = library.createIterator();
        System.out.println("\n==> Forward iteration:");
        displayLibrary(iterator);

        // Reverse iteration
        Iterator<Book> reverseIterator = library.createReverseIterator();
        System.out.println("\n==> Reverse iteration:");
        displayLibrary(reverseIterator);
    }

    private static Library getLibrary() {
        return new Library(List.of(
                new Book("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4"),
                new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5"),
                new Book("The Hobbit", "J.R.R. Tolkien", "978-0-618-00221-3")
        ));
    }

    private static void displayLibrary(Iterator<Book> iterator) {
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
