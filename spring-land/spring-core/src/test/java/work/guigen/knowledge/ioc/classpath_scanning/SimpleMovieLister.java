package work.guigen.knowledge.ioc.classpath_scanning;

import work.guigen.knowledge.ioc.classpath_scanning.mock.MovieFinder;

@Service
//@Service("myMovieLister")
public class SimpleMovieLister {

	private final MovieFinder movieFinder;

	public SimpleMovieLister(MovieFinder movieFinder) {
		this.movieFinder = movieFinder;
	}
}