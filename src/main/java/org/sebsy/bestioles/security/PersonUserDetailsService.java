package org.sebsy.bestioles.security;

import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PersonUserDetailsService implements UserDetailsService {

    private final PersonRepository persons;

    public PersonUserDetailsService(PersonRepository persons) {
        this.persons = persons;
    }

    @Override
    public UserDetails loadUserByUsername(String login) {
        Person p = persons.findByLogin(login).orElseThrow(() -> new UsernameNotFoundException(login));
        return User.withUsername(p.getLogin())
                .password(p.getMdp())
                .disabled(!p.isActive())
                .authorities(p.getRoles().stream()
                        .map(r -> new SimpleGrantedAuthority(r.getLabel()))
                        .toList())
                .build();
    }
}
