package aurora.supply_wok.platform.iam.acceptance;

import aurora.supply_wok.platform.iam.application.internal.queryservices.UserQueryServiceImpl;
import aurora.supply_wok.platform.iam.domain.model.aggregates.User;
import aurora.supply_wok.platform.iam.domain.model.queries.GetUserByEmailQuery;
import aurora.supply_wok.platform.iam.domain.model.queries.GetUserByIdQuery;
import aurora.supply_wok.platform.iam.domain.repositories.UserRepository;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class UserQueriesSteps {

    private UserRepository userRepository;
    private UserQueryServiceImpl userQueryService;
    private Optional<User> queryResult;

    @Before
    public void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        userQueryService = new UserQueryServiceImpl(userRepository);
        queryResult = Optional.empty();
    }

    @Given("a user account exists with id {long} and email {string}")
    public void aUserAccountExistsWithIdAndEmail(Long userId, String email) {
        var user = new User(email, "hashed_secret");
        user.setId(userId);
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
    }

    @Given("no account is registered under email {string}")
    public void noAccountIsRegisteredUnderEmail(String email) {
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());
    }

    @When("querying user account by id {long}")
    public void queryingUserAccountById(Long userId) {
        queryResult = userQueryService.handle(new GetUserByIdQuery(userId));
    }

    @When("querying user account by email {string}")
    public void queryingUserAccountByEmail(String email) {
        queryResult = userQueryService.handle(new GetUserByEmailQuery(email));
    }

    @Then("the queried user account is returned with email {string}")
    public void theQueriedUserAccountIsReturnedWithEmail(String expectedEmail) {
        assertThat(queryResult).isPresent();
        assertThat(queryResult.get().getEmail()).isEqualTo(expectedEmail);
    }

    @Then("no user account is found in the query result")
    public void noUserAccountIsFoundInTheQueryResult() {
        assertThat(queryResult).isEmpty();
    }
}
