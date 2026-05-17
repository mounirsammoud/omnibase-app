package fr.omnilog.omnibase_api.security.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.omnilog.omnibase_api.security.service.CustomUserDetailsService;
import fr.omnilog.omnibase_api.security.service.JwtService;
import fr.omnilog.omnibase_api.security.utilis.SecurityConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
// 1er filtre appelé, OncePerRequestFilter: s'assure que le filtre s'exécute une fois pour chaque requête
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    protected boolean shouldNotFilter(@NonNull HttpServletRequest request) throws ServletException {
        String path = request.getServletPath();
        return path.startsWith("/users/login") || 
               path.endsWith(".png") || path.endsWith(".jpg") || 
               path.endsWith(".jpeg") || path.endsWith(".gif");
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {

            final String authHeader = request.getHeader(SecurityConstants.AUTHORIZATION);
            final String jwt;
            final String username;

            if(authHeader != null && authHeader.startsWith(SecurityConstants.TOKEN_PREFIX)){
                jwt = authHeader.substring(7);
                // Checking de la validité du token
                boolean isTokenExpired = jwtService.isTokenExpired(jwt);
                if(isTokenExpired){
                    addMessageToResponse(response, SecurityConstants.TOKEN_EXPIRED);
                    return;
                }else {
                    username = jwtService.extractUsername(jwt);
                    if(username.isEmpty()){
                        addMessageToResponse(response, SecurityConstants.TOKEN_INVALID);
                        return;
                    }else {
                        // if he is not Authenticated
                        if(SecurityContextHolder.getContext().getAuthentication() == null){
                            // Get userDetails to databases
                            UserDetails userDetails = this.customUserDetailsService.loadUserByUsername(username);

                            if(userDetails == null){
                                addMessageToResponse(response, SecurityConstants.USERNAME_NOT_FOUND);
                                return;
                            }else {
                                if(!jwtService.isTokenValid(jwt,userDetails.getUsername())){
                                    addMessageToResponse(response, SecurityConstants.TOKEN_INVALID);
                                    return;
                                }
                                // check if user and token is valid
                                UsernamePasswordAuthenticationToken authToken =
                                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                                SecurityContextHolder.getContext().setAuthentication(authToken);
                            }
                        }
                    }
                }
            }



            filterChain.doFilter(request,response);
    }


    private void addMessageToResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("message", message);
        errorResponse.put("hasError", "true");
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonErrorResponse = objectMapper.writeValueAsString(errorResponse);
        response.getWriter().write(jsonErrorResponse);
    }

}
