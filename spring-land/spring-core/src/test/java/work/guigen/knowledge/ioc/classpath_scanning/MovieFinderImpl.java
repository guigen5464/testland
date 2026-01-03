package work.guigen.knowledge.ioc.classpath_scanning;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;
import work.guigen.knowledge.ioc.classpath_scanning.mock.MovieFinder;

@Scope("prototype")
@Repository
public class MovieFinderImpl implements MovieFinder {
	// ...
}