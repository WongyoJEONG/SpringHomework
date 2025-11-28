package net.datasa.web3_1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity // DB의 테이블과 매핑되는 클래스
@Table(name = "member") // member 테이블
public class MemberEntity {
    @Id // primary key
    @Column(name="id", nullable = false, length = 30) // 테이블의 컬럼과 매핑됨, 테이블에 id 컬럼과 연동
    String userId;
    @Column(name="password", nullable = false, length = 100) // 컬럼 정보 알려주는 것임.
    String userPassword;
    @Column(name="name", nullable = false, length = 50)
    String userName; // 인티져는 널값이 들어와도 되니까, 상황에 맞게 판단. 여기서는 wrapper 클래스가 좋음. 어지간하면 기본자료형 쓰지 마삼.
    @Column(name="mobile", nullable = false, length = 100)
    String mobile; // 인티져는 널값이 들어와도 되니까, 상황에 맞게 판단. 여기서는 wrapper 클래스가 좋음. 어지간하면 기본자료형 쓰지 마삼.
}
