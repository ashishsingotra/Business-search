package com.ashish.elasticsearch_business.dto;

import ch.qos.logback.core.util.StringUtil;
import com.ashish.elasticsearch_business.exceptions.BadRequestException;
import org.springframework.util.StringUtils;

import java.util.Objects;

public record SuggestioRequestParameters(String prefix, Integer limit) {

    public SuggestioRequestParameters {
        if (!StringUtils.hasText(prefix)) {
            throw new BadRequestException("prefix can not be empty");
        }
        limit = Objects.requireNonNullElse(limit, 10);
    }
}
