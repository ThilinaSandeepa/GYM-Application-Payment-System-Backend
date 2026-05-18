package com.fitcore.payment.repository;

import com.fitcore.payment.model.Member;
import com.fitcore.payment.enums.MemberType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByEmail(String email);
    List<Member> findByMemberType(MemberType memberType);
}
