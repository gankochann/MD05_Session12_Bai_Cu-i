package ra.name.controller;

import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ra.name.dto.AccountDto;
import ra.name.dto.AccountLogin;
import ra.name.dto.AccountLoginDto;
import ra.name.model.Account;
import ra.name.security.jwt.JWTService;
import ra.name.security.principal.MyAccountDetail;
import ra.name.service.AccountService;

@RestController
@Slf4j
public class AccountController {
    @Autowired
    private AccountService accountService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTService jwtService;

    @PostMapping("/api/v1/accounts/register")
    public ResponseEntity<Account> register(@RequestBody AccountDto accountDto){
        Account account = accountService.register(accountDto);
        if(account!= null){
            log.info("theem thanh cong");
            return new ResponseEntity<>(account , HttpStatus.CREATED);
        }else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/api/v1/accounts/login")
    public ResponseEntity<AccountLogin> login(@RequestBody AccountLoginDto accountLoginDto)throws BadRequestException {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            accountLoginDto.getUsername(),
                            accountLoginDto.getPassword()
                    )
            );
        }catch (AuthenticationException e){
            throw new BadRequestException(e.getMessage());
        }
        MyAccountDetail myAccountDetail = (MyAccountDetail) authentication.getPrincipal();
        String token = jwtService.gererateToken(accountLoginDto.getUsername());
        AccountLogin accountLogin = AccountLogin.builder()
                .username(myAccountDetail.getUsername())
                .accessToken(token)
                .build();
        log.info("login thanh cong");
        return new ResponseEntity<>(accountLogin, HttpStatus.OK);

    }

}
