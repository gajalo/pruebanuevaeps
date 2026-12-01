package com.gabriellopez.prueba.nuevaeps.app.auth.services;

import com.gabriellopez.prueba.nuevaeps.app.auth.entities.Usuario;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TokenService {

    private final JwtEncoder jwtEncoder;

    public TokenService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String generarToken(Usuario usuario) {
        Instant ahora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("nuevaeps")
                .issuedAt(ahora)
                .expiresAt(ahora.plusSeconds(3600))
                .subject(usuario.getCorreo())
                .claim("idUsuario", usuario.getIdUsuario())
                .build();

        return jwtEncoder
                .encode(JwtEncoderParameters.from(claims))
                .getTokenValue();
    }

}
