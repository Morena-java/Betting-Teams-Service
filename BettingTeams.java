package betservices.rest.betservices.model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BettingTeams {
    @Id
    private String name;

    private String leagueType;

    private String stadium;

    private Integer goalsScored;


}
