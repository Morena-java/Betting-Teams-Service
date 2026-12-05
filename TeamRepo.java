package betservices.rest.betservices.repository;

import betservices.rest.betservices.model.BettingTeams;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TeamRepo extends MongoRepository<BettingTeams,String> {

}
