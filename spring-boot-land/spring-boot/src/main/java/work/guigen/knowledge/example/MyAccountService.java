package work.guigen.knowledge.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import work.guigen.knowledge.example.mock.AccountService;
import work.guigen.knowledge.example.mock.RiskAssessor;

import java.io.PrintStream;

@Service
public class MyAccountService implements AccountService {

	private final RiskAssessor riskAssessor;

	private final PrintStream out;

	/**
	 * If a bean has more than one constructor, you will need to mark the one you want Spring to use with @Autowired
	 */
	@Autowired
	public MyAccountService(RiskAssessor riskAssessor) {
		this.riskAssessor = riskAssessor;
		this.out = System.out;
	}

	public MyAccountService(RiskAssessor riskAssessor, PrintStream out) {
		this.riskAssessor = riskAssessor;
		this.out = out;
	}

	// ...
}