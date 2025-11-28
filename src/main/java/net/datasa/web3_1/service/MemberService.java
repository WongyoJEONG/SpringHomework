package net.datasa.web3_1.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web3_1.dto.MemberDTO;
import net.datasa.web3_1.entity.MemberEntity;
import net.datasa.web3_1.repositiory.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@Slf4j
public class MemberService {
    @Autowired
    MemberRepository memberRepository;

    // dto는 재료보관 -> 엔티티가 창고가는것
    //회원가입 기능
    public void join(MemberDTO memberDTO) {
        MemberEntity memberEntity = new MemberEntity();
        memberEntity.setUserId(memberDTO.getUserId());
        memberEntity.setUserPassword(memberDTO.getUserPassword());
        memberEntity.setUserName(memberDTO.getUserName());
        memberEntity.setMobile(memberDTO.getMobile());

        //저장시켜라
        memberRepository.save(memberEntity);
    }

    // 회원 조회 기능
    public List<MemberDTO> selectAll() {
        List<MemberEntity> entityList = memberRepository.findAll();
        List<MemberDTO> dtoList = new ArrayList<>();
        //DTO 담을 ArrayList 생성
        //반복문으로 DTO객체 entity 값 저장
        // ArrayList에 DTO 추가
        // ArrayList 리턴
        // DTO랑 이름 똑같은가 보기.
        //엔티티는 데이터 날 것 -> DTO가 접시
        for (MemberEntity entity : entityList) {
            MemberDTO dto = new MemberDTO();

            dto.setUserId(entity.getUserId());
            dto.setUserPassword(entity.getUserPassword());
            dto.setUserName(entity.getUserName());
            dto.setMobile(entity.getMobile());

            dtoList.add(dto);
        }
        return dtoList;
    }

    //로그인
    public MemberDTO login(MemberDTO memberDTO) {
        MemberEntity memberEntity = memberRepository.findById(memberDTO.getUserId()).orElse(null);
        if (memberEntity != null) {
            if (memberEntity.getUserPassword().equals(memberDTO.getUserPassword())) {
                MemberDTO result = new MemberDTO();
                result.setUserId(memberEntity.getUserId()); // 이거 까먹어서 30분날렸다.
                result.setUserName(memberEntity.getUserName());
                result.setUserPassword(memberEntity.getUserPassword());
                result.setMobile(memberEntity.getMobile());
                return result;
            }
        } return null;
    }
}