package com.eduTrack.services;

import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.eduTrack.Repository.EmployeeRepository;
import com.eduTrack.config.JwtService;
import com.eduTrack.dto.AuthResponse;
import com.eduTrack.model.EmployeeBO;

@Service
public class AuthenticationService implements UserDetailsService {

//    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService JwtService;

    public AuthenticationService(EmployeeRepository employeeRepository,@Lazy AuthenticationManager authenticationManager,
                                 PasswordEncoder passwordEncoder, JwtService jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
        this.JwtService = jwtUtil;
    }

    public AuthResponse authenticate(String username, String password) {
//        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

        EmployeeBO user = employeeRepository.findByPayrollId(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        
        

        String token = JwtService.generateToken(username);
        
        // Update last login time
        user.setLastLoginDateTime(new java.util.Date());
        employeeRepository.save(user);

        return new AuthResponse( String.valueOf(user.getEmployeeId()),user.getName(), token);
    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        return employeeRepository.findByPayrollId(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
//    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        EmployeeBO employee = employeeRepository.findByPayrollId(username)
                .orElseThrow(() -> new UsernameNotFoundException("Employee not found: " + username));
        return new EmployeeDetailsServiceImp(employee);
    }

	
	
}


