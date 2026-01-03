package work.guigen.knowledge.ioc.classpath_scanning;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import work.guigen.knowledge.ioc.annotation_based.mock.MovieCatalog;

@Component
@Qualifier("Action")
public class ActionMovieCatalog implements MovieCatalog {
	// ...
}