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

@Service
@RequiredArgsConstructor
public class HackerNewsCollectorService implements NewsCollector {

    private final RestClient restClient;

    @Override
    public List<NewsDto> collect() {

        Long[] ids = restClient.get()
                .uri("https://hacker-news.firebaseio.com/v0/newstories.json")
                .retrieve()
                .body(Long[].class);

        List<NewsDto> newsList = new ArrayList<>();

        for(int i=0;i<10;i++){

            HackerNewsItemDto item =
                    restClient.get()
                            .uri("https://hacker-news.firebaseio.com/v0/item/" + ids[i] + ".json")
                            .retrieve()
                            .body(HackerNewsItemDto.class);

            newsList.add(

                    NewsDto.builder()
                            .source("Hacker News")
                            .title(item.getTitle())
                            .link(item.getUrl())
                            .description("")
                            .publishedAt(
                                    Instant.ofEpochSecond(item.getTime())
                                            .toString()
                            )
                            .build()

            );

        }

        return newsList;
    }

}