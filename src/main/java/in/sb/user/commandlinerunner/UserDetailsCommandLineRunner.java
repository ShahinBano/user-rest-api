package in.sb.user.commandlinerunner;

import in.sb.user.entity.UserDetails;
import in.sb.user.repository.UserDetailsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class UserDetailsCommandLineRunner implements CommandLineRunner {

    private Logger logger = LoggerFactory.getLogger(getClass());

    private UserDetailsRepository repository;

    public UserDetailsCommandLineRunner(UserDetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
            repository.save(new UserDetails(1L,"Ranga","Admin"));
        repository.save(new UserDetails(2L,"Panga","Admin"));
        repository.save(new UserDetails(3L,"Changa","Admin"));

        List<UserDetails> users = repository.findByRole("Admin");

        users.forEach(user->logger.info(user.toString()));

    }
}
