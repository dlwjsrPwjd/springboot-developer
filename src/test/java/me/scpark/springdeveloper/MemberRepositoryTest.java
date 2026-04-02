package me.scpark.springdeveloper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @Test
    @Sql("/insert-members.sql")
    void getAllMembers() {
        //given(준비)

        //when(실행)
        List<Member> members = memberRepository.findAll(); //select * from member;

        //then(검증)
        assertThat(members.size()).isEqualTo(3);
    }

    @Test
    @Sql("/insert-members.sql")
    void getMemberById() {
        //given

        //when
        Member member = memberRepository.findById(2L).get();
        //then
        assertThat(member.getName()).isEqualTo("B");
    }

    @Test
    @Sql("/insert-members.sql")
    void getMemberByName() {
        //given

        //when
        // 이름이 'c'인 member 검색: select * from member where name = name;
        Member member = memberRepository.findByName("C").get();
        //then
        assertThat(member.getId()).isEqualTo(3);
    }
    @Test
    void saveMember() {
        Member m = new Member("kjw");
        Member savedMember = memberRepository.save(m);
        assertThat(savedMember.getId()).isNotNull();
        Long id = savedMember.getId();
        Optional<Member> result = memberRepository.findById(id);
        Member member = result.get();
        String name = member.getName();
        assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("kjw");
    }
}
