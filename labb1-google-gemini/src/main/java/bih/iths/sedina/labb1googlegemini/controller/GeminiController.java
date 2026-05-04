package bih.iths.sedina.labb1googlegemini.controller;

import bih.iths.sedina.labb1googlegemini.model.Gemini;
import bih.iths.sedina.labb1googlegemini.repository.GeminiRepository;
import bih.iths.sedina.labb1googlegemini.service.GeminiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping()
public class GeminiController {

    private final GeminiService geminiService;
    private final GeminiRepository geminiRepository;

    public GeminiController(GeminiService geminiService, GeminiRepository geminiRepository) {
        this.geminiService = geminiService;
        this.geminiRepository = geminiRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("geminiList", geminiRepository.findAll());
        return "index";
    }

    @PostMapping("/ask")
    public String ask(@RequestParam String prompt) {
        String answer = geminiService.askGemini(prompt);
        Gemini gemini = new Gemini(prompt, answer);
        geminiRepository.save(gemini);
        return "redirect:/";
    }
}
