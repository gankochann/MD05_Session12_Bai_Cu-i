package ra.name.security.jwt;

import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;

import java.util.Date;

@Service
@Slf4j
public class JWTService {
    private Long jwtExpiration = 900000L;

    private String jwtScret = "gan_ko";

    //tao token
    public String gererateToken(String username){
        return Jwts.builder()
                //set payload trong jwt
                .setSubject(username)
                //set time start
                .setIssuedAt(new Date(System.currentTimeMillis()))
                //set time end
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                //set chu ky trong jwt
                .signWith(SignatureAlgorithm.HS256, jwtScret)
                .compact();
    }

    //giai ma token

    public String getSubjectFromToken(String token){
        return Jwts.parser()
                .setSigningKey(jwtScret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    //validate jwt
    public boolean validateToken(String token){
        try {
            Jwts.parser().setSigningKey(jwtScret).parseClaimsJws(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            log.error("un authentication {}",e.getMessage());
            return false;
        }
    }

}
