package com.project.ainews.collector.service;

import com.project.ainews.collector.dto.HackerNewsItemDto;
import com.project.ainews.collector.dto.NewsDto;
import com.project.ainews.collector.collector.NewsCollector;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URL;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

@Service
@RequiredArgsConstructor
public class HackerNewsCollectorService implements NewsCollector {

    private final RestClient restClient;
    private final ExecutorService executorService;

    @Override
    public List<NewsDto> collect() {

        Long[] ids = restClient.get()
                .uri("https://hacker-news.firebaseio.com/v0/newstories.json")
                .retrieve()
                .body(Long[].class);

        List<CompletableFuture<NewsDto>> futures = new ArrayList<>();

        for (int i = 0; i < 10; i++) {

            Long id = ids[i];

            futures.add(
                CompletableFuture.supplyAsync(() -> {

                    HackerNewsItemDto item =
                        restClient.get()
                            .uri("https://hacker-news.firebaseio.com/v0/item/" + id + ".json")
                            .retrieve()
                            .body(HackerNewsItemDto.class);

                    return NewsDto.builder()
                        .source("Hacker News")
                        .title(item.getTitle())
                        .link(item.getUrl())
                        .description("")
                        .publishedAt(
                                Instant.ofEpochSecond(item.getTime()).toString()
                        )
                        .build();

                }, executorService)

            );
        }

        List<NewsDto> result = futures.stream()
                .map(CompletableFuture::join)
                .toList();

        return result;
    }

}