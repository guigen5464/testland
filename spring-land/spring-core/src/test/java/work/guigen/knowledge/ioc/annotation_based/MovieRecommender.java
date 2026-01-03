package work.guigen.knowledge.ioc.annotation_based;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import work.guigen.knowledge.ioc.annotation_based.mock.MovieCatalog;

public class MovieRecommender {
	private final String catalog;

	public MovieRecommender(@Value("${catalog.name:defaultCatalog}") String catalog) {
		this.catalog = catalog;
	}

//	public MovieRecommender(@Value("#{systemProperties['user.catalog'] + 'Catalog' }") String catalog) {
//		this.catalog = catalog;
//	}

	@Autowired
	@Qualifier("main")
	private MovieCatalog movieCatalog;

	// ...

//	private final Map<String, Integer> countOfMoviesPerCatalog;
//
//	public MovieRecommender(
//			@Value("#{{'Thriller': 100, 'Comedy': 300}}") Map<String, Integer> countOfMoviesPerCatalog) {
//		this.countOfMoviesPerCatalog = countOfMoviesPerCatalog;
//	}
}