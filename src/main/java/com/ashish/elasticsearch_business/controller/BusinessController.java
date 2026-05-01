package com.ashish.elasticsearch_business.controller;

import com.ashish.elasticsearch_business.dto.SearchRequestParameters;
import com.ashish.elasticsearch_business.dto.SearchResponse;
import com.ashish.elasticsearch_business.dto.SuggestioRequestParameters;
import com.ashish.elasticsearch_business.service.SearchService;
import com.ashish.elasticsearch_business.service.SuggestionService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class BusinessController {

    private final SearchService searchService;

    private final SuggestionService suggestionService;

    public BusinessController(SearchService searchService, SuggestionService suggestionService) {
        this.searchService = searchService;
        this.suggestionService = suggestionService;
    }


    @GetMapping("/api/suggestions")
    public List<String> suggest(SuggestioRequestParameters parameters) {
        return this.suggestionService.fetchSuggestions(parameters);
    }

    @GetMapping("/api/search")
    public SearchResponse search(SearchRequestParameters parameters){
        return  this.searchService.search(parameters);
    }
}
