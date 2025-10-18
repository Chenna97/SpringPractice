package com.movieapp.service;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.movieapp.exception.MovieNotFoundException;
import com.movieapp.model.Genre;
import com.movieapp.model.Movie;
import com.movieapp.model.MovieDto;
import com.movieapp.repository.IMovieRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MovieServiceImpl implements IMovieService {
	
	
	private final IMovieRepository movieRepository;
	
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public void addMovie(MovieDto movieDto) {
		Movie movie = mapper.map(movieDto, Movie.class);
		movieRepository.save(movie);
		
	}

	@Override
	public void updateMovie(MovieDto movieDto) {
		// convert productdto object to product entity object
		Movie movie = mapper.map(movieDto, Movie.class);
		// call the method of repository
		movieRepository.save(movie);
		
	}

	@Override
	public void deleteMovie(long movieId) {
		movieRepository.deleteById(movieId);
		
	}
	
	

	@Override
	public List<MovieDto> getAllMovies() {
		
		return movieRepository.findAll().stream().map(movie->mapper.map(movie,MovieDto.class)).toList();
	}


	@Override
	public MovieDto getById(long movieId) throws MovieNotFoundException {
		Movie movie = movieRepository.findById(movieId)
				.orElseThrow(()-> new MovieNotFoundException("invalid id"));
		return mapper.map(movie, MovieDto.class);
	}

	

	@Override
	public List<MovieDto> getByLanguage(String language) throws MovieNotFoundException {
		List<Movie> movies = movieRepository.findByLanguage(language);

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException("No movies found with language: " + language);
	    }

	    return movies.stream()
	                 .map(movie -> mapper.map(movie, MovieDto.class))
	                 .toList();
	}

	@Override
	public List<MovieDto> getByGenre(String genre) throws MovieNotFoundException {
		
		try {
	        Genre genreEnum = Genre.valueOf(genre.toUpperCase());
	        List<Movie> movies = movieRepository.findByGenre(genreEnum);

	        if (movies.isEmpty()) {
	            throw new MovieNotFoundException("No movies found with genre: " + genre);
	        }

	        return movies.stream()
	                     .map(movie -> mapper.map(movie, MovieDto.class))
	                     .toList();
	    } catch (IllegalArgumentException ex) {
	        throw new MovieNotFoundException("Invalid genre: " + genre);
	    }
	}
	
//	@Override
//	public List<MovieDto> getByFormat(String format) throws MovieNotFoundException {
//		List<Movie> movies = movieRepository.findByFormat(format);
//
//	    try {
//			if (movies.isEmpty()) {
//			    throw new MovieNotFoundException("No movies found with the given rating : " +format );
//			}
//		} catch (MovieNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//	    return movies.stream()
//	                 .map(movie -> mapper.map(movie, MovieDto.class))
//	                 .toList();
//	}

	@Override
	public List<MovieDto> getByLanguageAndGenre(String language, String genre) throws MovieNotFoundException {
		
		Genre genreEnum;
	    try {
	        genreEnum = Genre.valueOf(genre.toUpperCase());
	    } catch (IllegalArgumentException e) {
	        throw new MovieNotFoundException("Invalid genre: " + genre);
	    }

	    List<Movie> movies = movieRepository.findByLanguageAndGenre(language, genreEnum);

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException("No movies found with language: " + language + " and genre: " + genre);
	    }

	    return movies.stream()
	                 .map(movie -> mapper.map(movie, MovieDto.class))
	                 .toList();
	}
	
	
	
	
	@Override
	public List<MovieDto> getMoviesWithRatingsAbove(int ratings) throws MovieNotFoundException {
		List<Movie> movies = movieRepository.findMoviesWithRatingsAbove(ratings);

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException("No movies found with the given rating : " +ratings );
	    }

	    return movies.stream()
	                 .map(movie -> mapper.map(movie, MovieDto.class))
	                 .toList();
	}
	
	@Override
	public List<MovieDto> getByReleasedYear(int year) throws MovieNotFoundException {
		List<Movie> movies = movieRepository.findByReleasedYear(year);

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException("No movies found with the given year: " +year );
	    }

	    return movies.stream()
	                 .map(movie -> mapper.map(movie, MovieDto.class))
	                 .toList();
	}

	@Override
	public List<MovieDto> getByLanguageAndYear(String language, int year) throws MovieNotFoundException {
		
		List<Movie> movies = movieRepository.findByLanguageAndReleasedYear(language,year);

	    try {
			if (movies.isEmpty()) {
			    throw new MovieNotFoundException("No movies found with the given language::"+language +" and Year" +year );
			}
		} catch (MovieNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    return movies.stream()
	                 .map(movie -> mapper.map(movie, MovieDto.class))
	                 .toList();
		
	}

	
	
	
	
	@Override
	public List<MovieDto> searchByTitle(String title) throws MovieNotFoundException {
		List<Movie> movies = movieRepository.searchByTitle("%"+title+"%");
		

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException("No movies found with the given title : " +title );
	    }

	    return movies.stream()
	                 .map(movie -> mapper.map(movie, MovieDto.class))
	                 .toList();
		
		
		
	}

	@Override
	public List<MovieDto> getMoviesReleasedAfter(LocalDate date) throws MovieNotFoundException {
	List<Movie> movies = movieRepository.findByMoviesReleasedAfter(date);
		
		if(movies.isEmpty()) {
			throw new MovieNotFoundException("No Movies available with given  :: "+date);
		}
		
		return movies.stream().map(movie->mapper.map(movie, MovieDto.class)).toList();
	}

	

@Override
public void updateMovie(long movieId,String title) {
	 movieRepository.updateMovie(movieId, title);
}



@Override
public List<MovieDto> getByGreaterRating(int ratings) throws MovieNotFoundException {
	List<Movie> movies = movieRepository.findByGreaterRating(ratings);
	
	if(movies.isEmpty()) {
		throw new MovieNotFoundException("No Movies available with given  :: "+ratings);
	}
	
	return movies.stream().map(movie->mapper.map(movie, MovieDto.class)).toList();
}

@Override
public List<MovieDto> getByFormat(String propertyName, String format) throws MovieNotFoundException {
	Sort sortType = Sort.by(Direction.ASC,propertyName );
	
List<Movie> movies = movieRepository.findByFormat(sortType,format);
	
	if(movies.isEmpty()) {
		throw new MovieNotFoundException("No Movies available with given sorted :: "+format);
	}
	
	return movies.stream().map(movie->mapper.map(movie, MovieDto.class)).toList();
	
}

@Override
public List<MovieDto> getByPagedMovies(int pageNo, int pageSize) {
	
	Pageable pageable = Pageable.ofSize(pageSize);
	
	List<MovieDto> movies = movieRepository.findAll(pageable)
			.stream()
			//convert one by one entity to dto object
			.map(movie->mapper.map(movie, MovieDto.class))
			.toList();
	return movies;
	
	
	
}







	

	
	
	
}
