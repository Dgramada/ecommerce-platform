package com.dgramada.authservice.auth

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("jwt")
data class JwtConfigProps(
    val issuer: String,
    val secret: String,
    val expirationMinutes: Long,
    val refreshExpirationDays: Long,
)
