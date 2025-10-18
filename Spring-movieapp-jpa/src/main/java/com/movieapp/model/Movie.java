package com.movieapp.model;

import java.time.LocalDate;

import org.hibernate.annotations.NamedQueries;
import org.hibernate.annotations.NamedQuery;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity



@NamedQueries(value = {
@NamedQuery(name = "findByMoviesWithRatingsAbove",
				query="from Movie m where m.ratings>?1"),
@NamedQuery(name = "findByReleasedYear",
    query="from Movie m where FUNCTION('YEAR', m.releasedate) = :year "),
@NamedQuery(name = "findByLanguageAndReleasedYear",
query="from Movie m where  m.language= :language And FUNCTION('YEAR', m.releasedate) = :year")
})

public class Movie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Long movieId;
	@Column(length = 20)

	String title;
	@Column(length = 20)
	String language;
	@Enumerated(EnumType.STRING)
	Genre genre;
	@Column(length = 20)
	LocalDate releasedate;
	@Column(length = 20)
	String format;
	@Column(length = 20)
	int ratings;
	
	

}
