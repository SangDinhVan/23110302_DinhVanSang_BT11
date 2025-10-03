package sang.com.service;

import sang.com.domain.Role;
import sang.com.domain.User;
import sang.com.dto.*;
import sang.com.repository.RoleRepository;
import sang.com.repository.UserRepository;
import sang.com.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Map;
import java.util.Set;


@Service
public class AuthService {
    private final AuthenticationManager authManager;
    private final JwtService jwt;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;


    public AuthService(AuthenticationManager authManager, JwtService jwt, UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder encoder) {
        this.authManager = authManager; this.jwt = jwt; this.userRepo = userRepo; this.roleRepo = roleRepo; this.encoder = encoder;
    }


    public AuthResponse signup(SignupRequest req){
        if(userRepo.existsByEmail(req.getEmail())) throw new IllegalArgumentException("Email đã tồn tại");
        var roleUser = roleRepo.findByName("ROLE_USER").orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_USER").build()));
        var user = User.builder()
                .email(req.getEmail())
                .password(encoder.encode(req.getPassword()))
                .fullName(req.getFullName())
                .enabled(true)
                .roles(Set.of(roleUser))
                .build();
        userRepo.save(user);
        return issueTokens(user);
    }


    public AuthResponse signin(AuthRequest req){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        var user = userRepo.findByEmail(req.getEmail()).orElseThrow();
        return issueTokens(user);
    }


    public AuthResponse refresh(RefreshTokenRequest req){
        var email = jwt.extractSubject(req.getRefreshToken());
        var user = userRepo.findByEmail(email).orElseThrow();
        return issueTokens(user);
    }


    private AuthResponse issueTokens(User user) {
        var access = jwt.generateAccess(user.getEmail(), Map.of(
                "roles", user.getRoles().stream().map(Role::getName).toArray(String[]::new),
                "name", user.getFullName()
        ));
        var refresh = jwt.generateRefresh(user.getEmail());
        return new AuthResponse(access, refresh);
    }
}