package bih.iths.sedina.labb1googlegemini.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Gemini {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;
    @Column(length = 5000)
    private String answer;

    public Gemini(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public Gemini() {
    }
}
