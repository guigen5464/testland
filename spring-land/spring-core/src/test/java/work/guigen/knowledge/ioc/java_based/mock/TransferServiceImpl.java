package work.guigen.knowledge.ioc.java_based.mock;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class TransferServiceImpl implements TransferService {
    private AccountRepository accountRepository;

}
