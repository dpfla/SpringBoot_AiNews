package com.project.ainews.collector.service;

import com.project.ainews.collector.dto.NewsDto;
import com.rometools.rome.feed.synd.SyndEntry;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;
import org.springframework.stereotype.Service;
import com.project.ainews.collector.collector.NewsCollector;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@Service
public class OpenAiCollectorService implements NewsCollector {

    private static final String RSS_URL =
            "https://openai.com/news/rss.xml";

    @Override
    public List<NewsDto> collect() {

        List<NewsDto> newsList = new ArrayList<>();

        try {

            URL url = new URL(RSS_URL);

            SyndFeed feed = new SyndFeedInput().build(new XmlReader(url));

            for (SyndEntry entry : feed.getEntries()) {

                newsList.add(
                        NewsDto.builder()
                                .source("OpenAI")
                                .title(entry.getTitle())
                                .link(entry.getLink())
                                .description(
                                        entry.getDescription() != null ?
                                                entry.getDescription().getValue() : ""
                                )
                                .publishedAt(
                                        entry.getPublishedDate() != null ?
                                                entry.getPublishedDate().toString() : ""
                                )
                                .build()
                );

            }

        } catch (Exception e) {
            throw new RuntimeException("RSS 읽기 실패", e);
        }

        return newsList;
    }

}