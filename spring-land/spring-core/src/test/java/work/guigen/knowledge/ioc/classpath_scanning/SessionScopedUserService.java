package work.guigen.knowledge.ioc.classpath_scanning;

import org.springframework.context.annotation.ScopedProxyMode;

@Service
@SessionScope(proxyMode = ScopedProxyMode.INTERFACES)
public class SessionScopedUserService /*implements UserService*/ {
	// ...
}