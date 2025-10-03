package sang.com.dto;

import lombok.*;


@Getter @Setter
public class AuthRequest {
    private String email;
    private String password;
}
