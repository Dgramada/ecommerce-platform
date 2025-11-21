package com.dgramada.authservice.auth

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.stereotype.Component
import java.time.Instant

@Component
@EnableConfigurationProperties(JwtConfigProps::class)
class JwtService(
    private val jwtConfigProps: JwtConfigProps,
    private val encoder: JwtEncoder
) {

    fun generateJwtToken(userId: Long): String {
        val now = Instant.now()

        val claims: JwtClaimsSet = JwtClaimsSet.builder()
            .issuer(jwtConfigProps.issuer)
            .issuedAt(now)
            .expiresAt(now.plusSeconds(jwtConfigProps.expirationMinutes * 60L))
            .build()

        return encoder.encode(JwtEncoderParameters.from(claims)).tokenValue
    }
}
