package ra.name.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import ra.name.security.principal.MyAccountDetailService;

import java.io.IOException;

@Component
public class JWTTkenFilter extends OncePerRequestFilter {
    @Autowired
    protected JWTService jwtService;
    @Autowired
    protected MyAccountDetailService myAccountDetailService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = getToken(request);
            if(token != null && jwtService.validateToken(token)){
                //giai ma lay usernam tu object
                String username = jwtService.getSubjectFromToken(token);

                //tim userDetail
                UserDetails userDetails = myAccountDetailService.loadUserByUsername(username);

                //xac thuc
                Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                //luu vao securityContextHolder

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }catch (Exception e){}

        filterChain.doFilter(request,response);
    }

    public String getToken(HttpServletRequest request){
        String header = request.getHeader("Authorization");
        if(header != null && header.startsWith("Bearer ")){
            return header.substring(7);
        }
        return null;
    }
}
