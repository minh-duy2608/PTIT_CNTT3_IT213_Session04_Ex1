package controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/incident")
public class SystemConfigController {
    @Value("${spring.ai.openai.chat.model:Unknown}")
    private String currentModel;

    @Value("${spring.profiles.active:cloud}")
    private String activeProfile;

    @GetMapping("/config")
    public Map<String, Object> getSystemConfig() {
        Map<String, Object> response = new HashMap<>();
        response.put("activeProfile", activeProfile);
        response.put("currentLLMModel", currentModel);
        response.put("status", "Running without Ollama successfully");
        return response;
    }
}