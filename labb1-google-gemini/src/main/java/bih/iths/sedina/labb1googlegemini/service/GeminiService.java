package bih.iths.sedina.labb1googlegemini.service;


import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    public String askGemini(String prompt) {

        String apiKey = System.getenv("GOOGLE_API_KEY");

        Client client = new Client();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3-flash-preview",
                        prompt,
                        null
                );

        return response.text();
    }
}
