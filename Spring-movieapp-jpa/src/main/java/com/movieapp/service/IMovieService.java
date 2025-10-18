package com.movieapp.service;

import java.time.LocalDate;
import java.util.List;



import com.movieapp.exception.MovieNotFoundException;

import com.movieapp.model.MovieDto;

public interface IMovieService {
	
	List<MovieDto> getAllMovies();
	
	//crud operation
	void addMovie(MovieDto movieDto);
	void updateMovie(MovieDto movieDto);
	void deleteMovie(long movieId); 
	
	MovieDto getById(long movieId)throws MovieNotFoundException;
	
	
	
	 List<MovieDto> getByLanguage(String language) throws MovieNotFoundException;

	    
	    List<MovieDto> getByGenre(String genre) throws MovieNotFoundException;  

	    
	    List<MovieDto> searchByTitle(String Title) throws MovieNotFoundException;

	    
	    List<MovieDto> getMoviesReleasedAfter(LocalDate date)throws MovieNotFoundException;

	  
	    List<MovieDto> getMoviesWithRatingsAbove(int rating) throws MovieNotFoundException;

	   
	    List<MovieDto> getByReleasedYear(int year) throws MovieNotFoundException;

	    //List<MovieDto> getByFormat(String format) throws MovieNotFoundException;
	    
	    List<MovieDto> getByLanguageAndGenre(String language,String genre) throws MovieNotFoundException;;

		List<MovieDto> getByLanguageAndYear(String language, int year) throws MovieNotFoundException;

		
		void updateMovie(long movieId,String title)throws MovieNotFoundException;
		
		 List<MovieDto> getByGreaterRating(int ratings) throws MovieNotFoundException;
		    
		 
		    List<MovieDto> getByFormat(String propertyName, String format)throws MovieNotFoundException;
		
		  //pagination
			List<MovieDto> getByPagedMovies(int pageNo, int pageSize);

}
