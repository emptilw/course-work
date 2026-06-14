package coursework.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import coursework.member.model.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // поиск по имени/фамилии (оставляем как было)
    List<Member> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName,
            String lastName
    );

    // 🔥 ЛР3: бизнес-правило (уникальный email)
    Optional<Member> findByEmail(String email);
}