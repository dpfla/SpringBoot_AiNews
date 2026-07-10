package com.project.ainews.collector.service;

import com.project.ainews.collector.collector.NewsCollector;
import com.project.ainews.collector.dto.NewsDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsCollectService {

    private final List<NewsCollector> collectors;

    public List<NewsDto> collectAll() {

        List<NewsDto> result = new ArrayList<>();

        for (NewsCollector collector : collectors) {
            result.addAll(collector.collect());
        }

        return result;
    }
}