package io.github.rennabeeran.orumi.couple;

import io.github.rennabeeran.orumi.auth.User;
import io.github.rennabeeran.orumi.common.error.BadRequestException;
import org.springframework.stereotype.Service;

@Service
public class CoupleService {

    private final CoupleMemberRepository memberRepository;

    public CoupleService(CoupleMemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }

    public Couple getCoupleOf(Long userId){
        return memberRepository.findByUserId(userId)
                .orElseThrow(NotInCoupleException::new)
                .getCouple();
    }

    public User getMember(Couple couple, Long userId){
        return memberRepository.findByUserId(userId)
                .filter(member -> member.getCouple().getId().equals(couple.getId()))
                .map(CoupleMember::getUser)
                .orElseThrow(() -> new BadRequestException("OWNER_NOT_IN_COUPLE",
                        "The owner must be one of you two."));
    }
}
