package ra.name.security.principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ra.name.model.Account;
import ra.name.service.AccountService;

import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.List;

@Service
public class MyAccountDetailService implements UserDetailsService{
    @Autowired
    private AccountService accountService;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountService.findAccountByUsername(username);
        if(account != null){
            Collection<GrantedAuthority> grantedAuthorities = List.of(new SimpleGrantedAuthority("ROLE_" + account.getRole().toString()));
            return MyAccountDetail.builder()
                    .account(account)
                    .authorities(grantedAuthorities)
                    .build();
        }
        else {
            throw new UsernameNotFoundException(username);
        }
    }
}
