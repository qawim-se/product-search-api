package com.dev.productsearchapi.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ProductData {
    String itemId;
    String itemName;
}
