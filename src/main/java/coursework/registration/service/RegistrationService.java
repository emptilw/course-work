package coursework.registration.service;

import coursework.registration.dto.RegistrationCreateRequest;
import coursework.registration.dto.RegistrationResponse;
import coursework.registration.dto.RegistrationUpdateRequest;
import org.springframework.stereotype.Service;
import coursework.member.model.Member;
import coursework.member.repository.MemberRepository;
import coursework.registration.dto.*;
import coursework.registration.model.Registration;
import coursework.registration.repository.RegistrationRepository;
import coursework.workout.model.Workout;
import coursework.workout.repository.WorkoutRepository;

import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final MemberRepository memberRepository;
    private final WorkoutRepository workoutRepository;

    public RegistrationService(RegistrationRepository registrationRepository,
                               MemberRepository memberRepository,
                               WorkoutRepository workoutRepository) {
        this.registrationRepository = registrationRepository;
        this.memberRepository = memberRepository;
        this.workoutRepository = workoutRepository;
    }

    public RegistrationResponse create(RegistrationCreateRequest request) {

        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow();

        Workout workout = workoutRepository.findById(request.getWorkoutId())
                .orElseThrow();

        Registration registration = new Registration();
        registration.setRegistrationDate(request.getRegistrationDate());
        registration.setStatus(request.getStatus());
        registration.setMember(member);
        registration.setWorkout(workout);

        Registration saved = registrationRepository.save(registration);

        return mapToResponse(saved);
    }

    public List<RegistrationResponse> getAll() {
        return registrationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public RegistrationResponse getById(Long id) {
        return registrationRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    public RegistrationResponse update(Long id, RegistrationUpdateRequest request) {

        Registration reg = registrationRepository.findById(id)
                .orElseThrow();

        reg.setRegistrationDate(request.getRegistrationDate());
        reg.setStatus(request.getStatus());

        return mapToResponse(registrationRepository.save(reg));
    }

    public void delete(Long id) {
        registrationRepository.deleteById(id);
    }

    private RegistrationResponse mapToResponse(Registration r) {
        RegistrationResponse dto = new RegistrationResponse();

        dto.setId(r.getId());
        dto.setRegistrationDate(r.getRegistrationDate());
        dto.setStatus(r.getStatus());
        dto.setMemberId(r.getMember().getId());
        dto.setWorkoutId(r.getWorkout().getId());

        return dto;
    }
}