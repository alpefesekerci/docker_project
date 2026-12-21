package com.example.miniletterboxd;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class MovieController {
    private final MovieLogRepository repository;

    public MovieController(MovieLogRepository repository) {
        this.repository = repository;
    }

    @ModelAttribute("movie")
    public MovieLog newMovie() {
        return new MovieLog();
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("movies", repository.findAllByOrderByIdDesc());
        return "index";
    }

    @PostMapping("/movies")
    public String add(@Valid @ModelAttribute("movie") MovieLog movie,
                      BindingResult errors, Model model) {
        if (errors.hasErrors()) {
            return index(model);
        }
        repository.save(movie);
        return "redirect:/";
    }

    @PostMapping("/movies/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
