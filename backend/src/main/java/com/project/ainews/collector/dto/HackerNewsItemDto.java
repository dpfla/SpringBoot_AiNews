package com.project.ainews.collector.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HackerNewsItemDto {

    private Long id;

    private String title;

    private String url;

    private Long time;

    private Integer score;

    private String by;

}