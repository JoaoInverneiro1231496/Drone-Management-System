package shodrone.userManagement.domain;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * A {@link PasswordEncoder} implementation that encrypts passwords using BCrypt encryption.
 */
public final class PasswordHasher implements PasswordEncoder {

    private static final int STRENGTH = 12; // log rounds; default is 10

    private final BCryptPasswordEncoder encoder;

    /**
     * Constructs a {@code PasswordHasher} with a secure default strength.
     */
    public PasswordHasher() {
        this.encoder = new BCryptPasswordEncoder(STRENGTH);
    }

    /**
     * Encodes a raw password using BCrypt hashing algorithm.
     *
     * @param rawPassword the plain text password
     * @return the hashed password
     */
    @Override
    public String encode(CharSequence rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * Checks if a raw password matches the hashed password.
     *
     * @param rawPassword     the plain text password
     * @param encodedPassword the hashed password to compare with
     * @return true if passwords match, false otherwise
     */
    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}
