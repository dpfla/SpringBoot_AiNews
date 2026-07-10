package com.project.ainews.collector.collector;

import com.project.ainews.collector.dto.NewsDto;

import java.util.List;

public interface NewsCollector {

    List<NewsDto> collect();

}