package com.ashish.elasticsearch_business.dto;

import java.util.List;

public record Facet(String name,
                    List<FacetItem> items) {
}
