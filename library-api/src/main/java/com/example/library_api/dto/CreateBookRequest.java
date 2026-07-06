package com.example.library_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record CreateBookRequest(

        String title,

        String author,

        String publisher,

        int pageCount,

        LocalDate publishDate,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "1")

        @JsonProperty("category_id") Long categoryId

) {

}

