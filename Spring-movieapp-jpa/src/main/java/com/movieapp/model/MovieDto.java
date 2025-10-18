package com.movieapp.model;

import java.time.LocalDate;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data



public class MovieDto {

    private Long movieId;
    private String title;
    private String language;
    private Genre genre; 
    private LocalDate releaseDate;
    private String format;
    private int ratings;
}
