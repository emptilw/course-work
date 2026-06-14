package coursework.member.api;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import coursework.member.dto.MemberCreateRequest;
import coursework.member.dto.MemberResponse;
import coursework.member.dto.MemberUpdateRequest;
import coursework.member.service.MemberService;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @PostMapping
    public MemberResponse create(
            @Valid @RequestBody MemberCreateRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<MemberResponse> getAll() {

        return service.findAll();
    }

    @GetMapping("/{id}")
    public MemberResponse getById(@PathVariable Long id) {

        return service.findById(id);
    }

    @PutMapping("/{id}")
    public MemberResponse update(
            @PathVariable Long id,
            @Valid @RequestBody MemberUpdateRequest request) {

        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        service.delete(id);
    }
}