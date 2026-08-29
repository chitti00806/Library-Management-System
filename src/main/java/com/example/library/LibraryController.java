package com.example.library;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class LibraryController {

    private final List<Book> books = new ArrayList<>();

    public LibraryController() {
        books.add(new Book(1, "Java Programming", "James Gosling", false));
        books.add(new Book(2, "Spring Boot Basics", "Craig Walls", false));
        books.add(new Book(3, "Database Management", "Raghu Ramakrishnan", true));
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("books", books);
        return "index";
    }

    @PostMapping("/add")
    public String addBook(@RequestParam String title,
                           @RequestParam String author) {
        int nextId = books.stream()
                .mapToInt(Book::getId)
                .max()
                .orElse(0) + 1;

        books.add(new Book(nextId, title, author, false));
        return "redirect:/";
    }

    @GetMapping("/issue/{id}")
    public String issueBook(@PathVariable int id) {
        for (Book book : books) {
            if (book.getId() == id && !book.isIssued()) {
                book.setIssued(true);
                break;
            }
        }
        return "redirect:/";
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable int id) {
        for (Book book : books) {
            if (book.getId() == id && book.isIssued()) {
                book.setIssued(false);
                break;
            }
        }
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        books.removeIf(book -> book.getId() == id);
        return "redirect:/";
    }
}
