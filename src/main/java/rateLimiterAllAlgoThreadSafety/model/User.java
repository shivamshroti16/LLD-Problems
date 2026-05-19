package rateLimiterAllAlgoThreadSafety.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import rateLimiterAllAlgoThreadSafety.enums.Tier;

@Data
@AllArgsConstructor
public class User {

    private Integer userId;
    private Tier tier;


}
