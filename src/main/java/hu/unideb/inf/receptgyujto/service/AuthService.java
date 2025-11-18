package hu.unideb.inf.receptgyujto.service;

import hu.unideb.inf.receptgyujto.service.dto.BejelentkezesDto;
import hu.unideb.inf.receptgyujto.service.dto.RegisztracioDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface AuthService{
    public Long bejelentkezes(BejelentkezesDto bejelentkezesDto);
    public void regisztracio(RegisztracioDto regisztracioDto);
    public ResponseEntity<?> kijelentkezes(HttpServletRequest httpServletRequest);
}
