package com.dev.productsearchapi.dto;

import com.dev.productsearchapi.model.Product;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResponse {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<ProductData> data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Meta meta;
}
