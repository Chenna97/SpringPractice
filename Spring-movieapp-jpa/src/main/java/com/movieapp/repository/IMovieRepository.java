package com.movieapp.repository;


import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.movieapp.model.Genre;
import com.movieapp.model.Movie;


public interface IMovieRepository  extends  JpaRepository<Movie,Long> {
	
	//derived queries
		//findBy,queryBy,getBy,readBy
		List<Movie> findByLanguage( String language);
		List<Movie> findByGenre( Genre genreEnum);
		//  List<Movie> findByFormat(String format);
		  List<Movie> findByLanguageAndGenre(String language, Genre genre);
		
		//NamedQuery
		@Query(name = "findByMoviesWithRatingsAbove")
	    List<Movie> findMoviesWithRatingsAbove(@Param("rating") int ratings);

	    @Query(name = "findByReleasedYear")
	    List<Movie> findByReleasedYear(@Param("year") int year);

	    @Query(name = "findByLanguageAndReleasedYear")
	    List<Movie> findByLanguageAndReleasedYear(@Param("language") String language, @Param("year") int year);
	    
	    
	    //custom Query
	    @Query("from Movie m where m.title like ?1 ")
	    List<Movie> searchByTitle(String Title);

	    @Query("from Movie m where m.releasedate>?1")
	    List<Movie> findByMoviesReleasedAfter(LocalDate date);
	    
	  //using @Modifying
	    @Query(value= "update movie set title=?2 where movie_Id=?1", nativeQuery = true)
	    @Modifying
		void updateMovie(long movieId,String title);
	    
	  
	    
	  //native query - write query in sql - use column names
	    @Query(value= "select * from movie where ratings>?1",nativeQuery = true)
	    List<Movie> findByGreaterRating(int ratings);
	    
	  //sorting
	    List<Movie> findByFormat(Sort sort, String format);
	
	    
	    
	}
		
		
		
	
	
	
	


