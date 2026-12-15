package edu.shadsluiter.comments.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.shadsluiter.comments.data.CommentsDAO;
import edu.shadsluiter.comments.model.AppComment;

@Controller
public class MainController {

    // Simple in-memory DAO instance for now
    private final CommentsDAO commentsDAO = new CommentsDAO();

    // Show the page with the list of comments (optionally filtered by author)
    @GetMapping("/")
    public String index(@RequestParam(required = false) String author, Model model) {
        List<AppComment> allComments = commentsDAO.getComments();
        List<AppComment> displayed;

        if (author == null || author.trim().isEmpty()) {
            displayed = allComments;
        } else {
            displayed = new ArrayList<>();
            for (AppComment comment : allComments) {
                if (comment.getAuthor() != null
                        && comment.getAuthor().equalsIgnoreCase(author.trim())) {
                    displayed.add(comment);
                }
            }
        }

        model.addAttribute("comments", displayed);
        model.addAttribute("shownCount", displayed.size());
        model.addAttribute("totalCount", allComments.size());
        model.addAttribute("filterAuthor", author == null ? "" : author);
        return "index";  // resolves to src/main/resources/templates/index.html
    }

    // Handle the form submission
    @PostMapping("/submitComment")
    public String submitComment(String author, String content) {
        commentsDAO.addComment(author, content);

        // PRG pattern: redirect so refresh doesn't resubmit the form
        return "redirect:/";
    }

}