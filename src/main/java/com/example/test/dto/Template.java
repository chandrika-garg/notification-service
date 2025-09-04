package com.example.test.dto;

import com.example.test.enums.Channel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Template {
    private Channel channel;
    private String subject;
    private String body;

}