package com.project.ainews.collector.dto;
//뉴스 공통 객체
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDto {

    //출처
    private String source;

    private String title;

    private String link;

    private String description;

    private String publishedAt;

}