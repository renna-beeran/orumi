package io.github.rennabeeran.orumi.couple;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CoupleMemberRepository extends JpaRepository<CoupleMember, Long> {
    Optional<CoupleMember> findByUserId(Long userId);
}
