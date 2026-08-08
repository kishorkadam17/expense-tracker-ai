package com.kishor.expensetracker.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.kishor.expensetracker.service.GeminiService;

@Service
public class GeminiServiceImpl implements GeminiService {

    private final Client client;

    public GeminiServiceImpl(@Value("${gemini.api.key}") String apiKey) {
        this.client = Client.builder()
                .apiKey(apiKey)
                .build();
    }

    @Override
    public String generateInsight(String prompt) {

    	  try {

    	        System.out.println("===== Sending Prompt to Gemini =====");
    	        System.out.println(prompt);

    	        GenerateContentResponse response =
    	                client.models.generateContent(
    	                        "gemini-3.5-flash",
    	                        prompt,
    	                        null
    	                );

    	        System.out.println("===== Gemini Response =====");
    	        System.out.println(response);

    	        return response.text();

    	    } catch (Exception e) {

    	        e.printStackTrace();

    	        return "Unable to generate AI insight: " + e.getMessage();
    	    }
    }
}