package me.scpark.springdeveloper;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
// 기본 생성자 (JPA용)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
// 모든 필드를 인자로 받는 생성자 (테스트 코드에서 new Member(...) 사용 시 필요)
@AllArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", updatable = false)
    private String email;
}