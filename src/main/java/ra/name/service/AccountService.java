package ra.name.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.name.dto.AccountDto;
import ra.name.dto.AccountLogin;
import ra.name.dto.AccountLoginDto;
import ra.name.model.Account;
import ra.name.model.ROLE;
import ra.name.repository.IAccount;
import ra.name.security.jwt.JWTService;

@Service
public class AccountService {
    @Autowired
    private IAccount iAccount;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTService jwtService;
    //tim kiem theo username
    public Account findAccountByUsername(String username){
        return iAccount.findAccountByUsername(username);
    }

    public Account register(AccountDto accountDto){
        Account account = Account.builder()
                .username(accountDto.getUsername())
                .password(passwordEncoder.encode(accountDto.getPassword()))
                .phoneNumber(accountDto.getPhoneNumber())
                .fullName(accountDto.getFullName())
                .role(ROLE.EMPLOYEE)
                .build();
        try {
            return iAccount.save(account);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public AccountLogin login(AccountLoginDto accountLoginDto){
        Account account = findAccountByUsername(accountLoginDto.getUsername());
        if(account != null && passwordEncoder.matches(accountLoginDto.getUsername(),accountLoginDto.getPassword())){
            return AccountLogin.builder()
                    .username(accountLoginDto.getUsername())
                    .accessToken(jwtService.gererateToken(account.getUsername()))
                    .build();
        }else {
            return null;
        }
    }
}
