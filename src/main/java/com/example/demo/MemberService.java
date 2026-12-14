package com.example.demo;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class MemberService {

    private final Repository userRepository;
    private final ViolationRepository violationRepository;

    public MemberService(Repository userRepository, ViolationRepository violationRepository) {
        this.userRepository = userRepository;
        this.violationRepository = violationRepository;
    }

    public MemberDto findByIdAndPassword(String id, String password) {
        return userRepository.findByUsername(id)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> {
                    MemberDto dto = new MemberDto();
                    dto.setId(user.getUsername());
                    dto.setPassword(user.getPassword());
                    dto.setRole(user.getRole());
                    return dto;
                })
                .orElse(null);
    }
    public void save(MemberDto memberDto) {
        User user = new User();
        user.setUsername(memberDto.getId());
        user.setPassword(memberDto.getPassword());
        user.setFirstName(memberDto.getFirstName());
        user.setLastName(memberDto.getLastName());
        user.setPhoneNum(memberDto.getPhoneNum());
        user.setAddress(memberDto.getAddress());
        // 아이디가 "root"면 ADMIN, 나머지는 USER 권한 자동 부여
        user.setRole("owner5825".equals(memberDto.getId()) ? "MANAGER" : "EMPLOYEE");

        userRepository.save(user); }
    public List<User> findAllMembers() {
        return userRepository.findAll();
    }

    // 특정 회원의 Role 변경 (EMPLOYEE <-> MANAGER)
    public void updateRole(Integer userId, String newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("No exist account."));
        user.setRole(newRole);
        userRepository.save(user);}


    // 아이디로 최신 회원 정보 조회
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
    }


    // 특정 회원의 바이올레이션 리스트 조회
    public List<Violation> getViolationsByUser(User user) {
        return violationRepository.findByEmployeeId(user.getId());}

    public List<Violation> findAllViolations() {
        return violationRepository.findAll();
    }

    // 2. 바이올레이션 추가
    public void addViolation(Integer employeeId, Integer managerId, String type, String date, String time,String memo) {
        Violation v = new Violation();
        v.setEmployeeId(employeeId);
        v.setManagerId(managerId);
        v.setType(type);
        v.setDate(LocalDate.parse(date));
        v.setTime(LocalTime.parse(time));
        v.setMemo(memo);
        violationRepository.save(v);
    }

    // 3. 특정 바이올레이션 단건 조회 (수정 폼용)
    public Violation findViolationById(Integer id) {
        return violationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 위반 내역입니다."));
    }

    // 4. 바이올레이션 수정
    public void updateViolation(Integer id, String type, String date, String time, String memo) {
        Violation v = findViolationById(id);
        v.setType(type);
        v.setDate(LocalDate.parse(date));
        v.setTime(LocalTime.parse(time));
        v.setMemo(memo);
        violationRepository.save(v);
    }

    // 5. 직원 정보 수정 (ID로 조회 후 수정)
    public User findUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
    }

    public void updateMemberInfo(Integer id, String firstName, String lastName, Integer phoneNum, String address, String role) {
        User user = findUserById(id);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPhoneNum(phoneNum);
        user.setAddress(address);
        user.setRole(role);
        userRepository.save(user);}

    public List<User> findMembersByStatus(String status) {
        return userRepository.findByStatus(status);

    }
    public void terminatedMember(Integer id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setStatus("TERMINATED");
        userRepository.save(user);
    }

    // 복귀 처리
    public void restoreMember(Integer id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setStatus("ACTIVE");
        userRepository.save(user);
    }
}