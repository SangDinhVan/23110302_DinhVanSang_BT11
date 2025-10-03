package sang.com.dto;

import lombok.*;


@Getter @Setter
public class SignupRequest {
    private String email;
    private String password;
    private String fullName;
}