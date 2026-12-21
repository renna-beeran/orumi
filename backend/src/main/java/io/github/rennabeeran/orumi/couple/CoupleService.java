package io.github.rennabeeran.orumi.couple;

import org.springframework.stereotype.Service;

@Service
public class CoupleService {

    private final CoupleMemberRepository memberRepository;

    public CoupleService(CoupleMemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }

    public Couple getCoupleOf(Long userId){
        return memberRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("User is not in a couple"))
                .getCouple();
    }
}
