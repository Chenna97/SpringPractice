package com.movieapp;

import java.time.LocalDate;
import com.movieapp.service.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.movieapp.model.Genre;
import com.movieapp.model.MovieDto;
import com.movieapp.service.IMovieService;


@SpringBootApplication
public class SpringMovieappJpaApplication implements CommandLineRunner {

    private final MovieServiceImpl movieServiceImpl;

    SpringMovieappJpaApplication(MovieServiceImpl movieServiceImpl) {
        this.movieServiceImpl = movieServiceImpl;
    }

	public static void main(String[] args) {
		SpringApplication.run(SpringMovieappJpaApplication.class, args);
	}
	
	@Autowired
	private IMovieService movieService;

	@Override
	public void run(String... args) throws Exception {
		
		
		MovieDto MovieDto = new MovieDto( null, "RRR", "Telugu", Genre.ACTION, LocalDate.of(2022, 3, 25), "IMAX", 9);
		movieService.addMovie(MovieDto);
		
		MovieDto = new MovieDto(null, "Vikram", "Tamil", Genre.ACTION, LocalDate.of(2022, 6, 3), "3D", 8);
		movieService.addMovie(MovieDto);
		MovieDto = new MovieDto(null, "KGF Chapter 2", "Kannada", Genre.ACTION, LocalDate.of(2022, 4, 14), "IMAX", 9);
		movieService.addMovie(MovieDto);
		MovieDto = new MovieDto(null, "Pathaan", "Hindi", Genre.ACTION, LocalDate.of(2023, 1, 25), "2D", 7);
		movieService.addMovie(MovieDto);
		MovieDto = new MovieDto(null, "Drushyam2", "Malayalam", Genre.THRILLER, LocalDate.of(2021, 10, 28), "2D", 8);
		movieService.addMovie(MovieDto);
		MovieDto = new MovieDto( null, "Mirai", "Telugu", Genre.THRILLER, LocalDate.of(2025, 9, 25), "IMAX", 9);
		movieService.addMovie(MovieDto);
		
		
		
		System.out.println();
		movieService.getAllMovies().stream().forEach(System.out::println);
		System.out.println();
		System.out.println("calling by ID");
		System.out.println();
		MovieDto lmovie =  movieService.getById(5L);
		System.out.println(lmovie);
		System.out.println();
		
		// for updating
		lmovie.setTitle("RajaMouli RRR");
		lmovie.setRatings(8);
				movieService.updateMovie(lmovie);
				System.out.println();
					//for deleting
			//	movieService.deleteMovie(2);
		
		
				System.out.println();
			System.out.println("BY Language");
				movieService.getByLanguage("Telugu").stream().forEach(System.out::println);
				System.out.println();
				
				System.out.println("BY Gener");
				
				movieService.getByGenre("ACTION").stream().forEach(System.out::println);
				System.out.println();
				
				/*
				 * System.out.println("BY Format :: ");
				 * movieService.getByFormat("IMAX").stream().forEach(System.out::println);
				 * System.out.println();
				 */
				
				System.out.println("BY Language And Genre ");
				movieService.getByLanguageAndGenre("Tamil","Action" ).stream().forEach(System.out::println);
				System.out.println();
				
				
				
				System.out.println("BY Movies With Ratings Above");
				movieService.getMoviesWithRatingsAbove(8).stream().forEach(System.out::println);
				System.out.println();
				
				System.out.println("By Released Year ");
				movieService.getByReleasedYear(2022).stream().forEach(System.out::println);
				System.out.println();
				
				System.out.println("BY Language And ReleasedYear ");
				movieService.getByLanguageAndYear("Tamil",2022 ).stream().forEach(System.out::println);
				System.out.println();	
				
				
				System.out.println("searchByTitle ");
				movieService.searchByTitle("RRR").stream().forEach(System.out::println);
				System.out.println();	 
				
				
				System.out.println("searchByTitle ");
				LocalDate date = LocalDate.parse("2024-01-01");
				movieService.getMoviesReleasedAfter(date).forEach(System.out::println);
				System.out.println();
				
				System.out.println(" using modifying ");
				movieService.updateMovie(1, "RRR Oscar");
				System.out.println();
				
				
				  System.out.println("BY Format :: ");
				  movieService.getByFormat("title","IMAX" ).stream().forEach(System.out::println);
				  System.out.println();
				  
				 
				
				  System.out.println("BY Format :: ");
				  movieService.getByGreaterRating(8).stream().forEach(System.out::println);
				  System.out.println();
				  
				  System.out.println("paging");
					movieService.getByPagedMovies(1,2).stream().forEach(System.out::println);
					System.out.println();
					
				
				
				
		
	}

}
