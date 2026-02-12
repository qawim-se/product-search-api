package com.dev.productsearchapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/product-search/v1")
@RequiredArgsConstructor
@Tag(name = "Product Search", description = "API for searching products")
public class SearchController {

}