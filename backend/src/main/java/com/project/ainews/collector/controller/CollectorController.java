package com.project.ainews.collector.controller;

import com.project.ainews.collector.dto.NewsDto;
import com.project.ainews.collector.service.OpenAiCollectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/openai")
@RequiredArgsConstructor
public class CollectorController {

    private final OpenAiCollectorService openAiCollectorService;

    @GetMapping("/news")
    public List<NewsDto> getNews() {

        return openAiCollectorService.getNews();

    }

}