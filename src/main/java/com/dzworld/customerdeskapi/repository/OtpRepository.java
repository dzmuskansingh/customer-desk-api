package com.dzworld.customerdeskapi.repository;

import com.dzworld.customerdeskapi.entity.Otp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {

    List<Otp> findByEmailAndIsUsedFalse(String email);

    Optional<Otp> findByEmailAndOtpCodeAndIsUsedFalse(String email, String otpCode);

    @Modifying
    @Query("UPDATE Otp o SET o.isUsed = true WHERE o.email = ?1 AND o.isUsed = false")
    void markAllOtpsAsUsed(String email);

    @Modifying
    @Query("DELETE FROM Otp o WHERE o.expiresAt < CURRENT_TIMESTAMP")
    void deleteExpiredOtps();
}
