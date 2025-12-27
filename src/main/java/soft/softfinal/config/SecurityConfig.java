package soft.softfinal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import soft.softfinal.services.UserService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable);

        http.authorizeHttpRequests(authorize -> authorize
                                .requestMatchers("/", "/login", "/register", "/api/users/register", "/courses", "/faculties", "/css/**", "/js/**").permitAll()                        .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()

                        .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers("/api/faculties/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers("/api/groups/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers("/api/courses/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers("/api/schedules/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasAuthority("ROLE_ADMIN")

                        .requestMatchers("/teacher-panel/**").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/api/grades/assign").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/api/attendance/mark").hasAuthority("ROLE_TEACHER")

                        .requestMatchers("/my-grades").hasAuthority("ROLE_STUDENT")
                        .requestMatchers("/api/enrollments/**").hasAuthority("ROLE_STUDENT")

                        .requestMatchers("/profile", "/my-schedule").authenticated()

                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginPage("/login")
                        .loginProcessingUrl("/entering")
                        .defaultSuccessUrl("/profile", true)
                        .failureUrl("/login?error")
                        .usernameParameter("user_email")
                        .passwordParameter("user_password")
                )
                .logout(logout -> logout
                        .logoutUrl("/sign-out")
                        .logoutSuccessUrl("/login?logout")
                        .deleteCookies("JSESSIONID")
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/login?accessDenied")
                );

        return http.build();
    }
}