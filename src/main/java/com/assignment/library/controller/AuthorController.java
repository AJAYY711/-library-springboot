package com.assignment.library.controller;

import com.assignment.library.entity.Author;
import com.assignment.library.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    // READ: list all authors
    @GetMapping({"", "/", "/list"})
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        return "listAuthors";
    }

    // CREATE: show form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        return "addAuthor";
    }

    // CREATE: handle submission
    @PostMapping("/save")
    public String saveAuthor(@RequestParam String name,
                             @RequestParam String nationality,
                             @RequestParam String email,
                             RedirectAttributes ra) {
        try {
            Author author = new Author(name, nationality, email);
            authorService.saveAuthor(author);
            ra.addFlashAttribute("success", "Author added successfully!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Integrity violation: " + e.getMessage());
        }
        return "redirect:/authors/list";
    }

    // UPDATE: show pre-filled form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorService.getAuthorById(id));
        return "updateAuthor";
    }

    // UPDATE: handle update
    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @RequestParam String name,
                               @RequestParam String nationality,
                               @RequestParam String email,
                               RedirectAttributes ra) {
        Author updated = new Author(name, nationality, email);
        authorService.updateAuthor(id, updated);
        ra.addFlashAttribute("success", "Author updated successfully!");
        return "redirect:/authors/list";
    }
}

