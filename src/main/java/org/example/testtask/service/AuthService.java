package org.example.testtask.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.testtask.dto.LoginRequest;
import org.example.testtask.dto.LoginResponse;
import org.example.testtask.entity.Admin;
import org.example.testtask.entity.Company;
import org.example.testtask.repository.AdminRepository;
import org.example.testtask.repository.CompanyRepository;
import org.example.testtask.util.JwtUtil;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private JwtUtil jwtUtil;
    private final AdminRepository adminRepository;
    private final CompanyRepository companyRepository;


    public LoginResponse login(LoginRequest request){


        Admin admin = adminRepository.findByLoginAndPassword(
                request.getLogin(),
                request.getPassword()
        ).orElseThrow(
                ()-> new RuntimeException("Invalid data")
        );

        Integer companyId = adminRepository.getCompanyIdByAdminId(
                admin.getId()).orElseThrow(
                ()->new RuntimeException("No company for this Admin")
        );

        Company company = companyRepository.getCompanyById(companyId);

        if (company == null) {
            throw new RuntimeException("Company not found");
        }

        String token = jwtUtil.generateToken(admin,company);

        return  new LoginResponse(token);

    }

}
