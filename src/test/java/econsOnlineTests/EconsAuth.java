package econsOnlineTests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EconsAuth {
    private String email;
    private String password;
    private String lang;
    private Object idFavorites;
}
