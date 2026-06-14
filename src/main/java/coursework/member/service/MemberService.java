package coursework.member.service;

import org.springframework.stereotype.Service;
import coursework.exception.ResourceNotFoundException;
import coursework.member.dto.MemberCreateRequest;
import coursework.member.dto.MemberResponse;
import coursework.member.dto.MemberUpdateRequest;
import coursework.member.model.Member;
import coursework.member.repository.MemberRepository;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    public MemberResponse create(MemberCreateRequest request) {

        Member member = new Member();

        member.setFirstName(request.getFirstName());
        member.setLastName(request.getLastName());
        member.setEmail(request.getEmail());
        member.setPhone(request.getPhone());

        Member saved = repository.save(member);

        return toResponse(saved);
    }

    public List<MemberResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public MemberResponse findById(Long id) {

        Member member = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member not found"));

        return toResponse(member);
    }

    public MemberResponse update(Long id,
                                 MemberUpdateRequest request) {

        Member member = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member not found"));

        member.setFirstName(request.getFirstName());
        member.setLastName(request.getLastName());
        member.setEmail(request.getEmail());
        member.setPhone(request.getPhone());

        Member updated = repository.save(member);

        return toResponse(updated);
    }

    public void delete(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Member not found");
        }

        repository.deleteById(id);
    }

    private MemberResponse toResponse(Member member) {

        return new MemberResponse(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getEmail(),
                member.getPhone()
        );
    }
}
