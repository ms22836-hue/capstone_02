package com.example.demo;

import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {
    private final MemberService memberService;

    public HomeController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/")
    public String home() {
        return "login";
    }
@GetMapping("/login")
public String loginPage(Model model) {
    model.addAttribute("member", new MemberDto());
    return "login";
}
@PostMapping("/login")
public String login( @ModelAttribute
        MemberDto member,
        HttpSession session
) {
    MemberDto findMember = memberService.findByIdAndPassword
            (
                    member.getId(),
                    member.getPassword()
            );
    if (findMember  != null) {
        session.setAttribute("loginUser", findMember);
        if ("MANAGER".equals(findMember.getRole())) {
            return "redirect:/manager";
        } else {
            return "redirect:/member/detail?username="+findMember.getId();
        }
    }
    return "redirect:login?error=true";
}
@GetMapping("/logout")
public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/";
}
@GetMapping("/signup")
public String signupPage(Model model) {
        model.addAttribute("member", new MemberDto());
        return "signup";
}
@PostMapping("/signup")
public String signup(@ModelAttribute MemberDto member) {
        memberService.save(member);
        return "redirect:/login";
}

@GetMapping("/member/detail")
public String memberDetail(@RequestParam String username, Model model){
        User user = memberService.findByUsername(username);
        List<Violation> violations = memberService.getViolationsByUser(user);

        model.addAttribute("user", user);
        model.addAttribute("violations", violations);
        return "memberDetail";
    }
    // 매니저 메인 대시보드 (전체 직원 + 전체 바이올레이션 조회)
    @GetMapping("/manager")
    public String managerPage(HttpSession session, Model model) {
        MemberDto loginUser = (MemberDto) session.getAttribute("loginUser");
        // 비로그인 또는 매니저가 아니면 로그인 페이지로 튕겨내기
        if (loginUser == null || !"MANAGER".equals(loginUser.getRole())) {
            return "redirect:/login";
        }

        List<User> members = memberService.findMembersByStatus("ACTIVE");
        List<User> terminatedMembers = memberService.findMembersByStatus("TERMINATED");
        List<Violation> violations = memberService.findAllViolations();

        model.addAttribute("loginUser", loginUser);
        model.addAttribute("members", members);
        model.addAttribute("terminatedMembers", terminatedMembers);
        model.addAttribute("violations", violations);
        return "manager";
    }

    // 바이올레이션 추가 처리
    @PostMapping("/manager/violation/add")
    public String addViolation(@RequestParam("employeeId") Integer employeeId,
                               @RequestParam("type") String type,
                               @RequestParam("date") String date,
                               @RequestParam("time") String time,
                               @RequestParam(value = "memo", required = false) String memo,
                               HttpSession session) {
        MemberDto loginUser = (MemberDto) session.getAttribute("loginUser");
        User manager = memberService.findByUsername(loginUser.getId()); // 현재 로그인한 매니저의 PK 조회

        memberService.addViolation(employeeId, manager.getId(), type, date, time, memo);
        return "redirect:/manager";
    }

    // 바이올레이션 수정 페이지 이동
    @GetMapping("/manager/violation/edit/{id}")
    public String editViolationForm(@PathVariable("id") Integer id, Model model) {
        Violation violation = memberService.findViolationById(id);
        model.addAttribute("violation", violation);
        return "editViolation";
    }

    // 바이올레이션 수정 처리
    @PostMapping("/manager/violation/edit/{id}")
    public String editViolation(@PathVariable("id") Integer id,
                                @RequestParam("type") String type,
                                @RequestParam("date") String date,
                                @RequestParam("time") String time,
                                @RequestParam(value = "memo", required = false) String memo) {
        memberService.updateViolation(id, type, date, time, memo);
        return "redirect:/manager";
    }

    // 직원 정보 수정 페이지 이동
    @GetMapping("/manager/member/edit/{id}")
    public String editMemberForm(@PathVariable("id") Integer id, Model model) {
        User member = memberService.findUserById(id);
        model.addAttribute("member", member);
        return "editinfo";
    }

    // 직원 정보 수정 처리
    @PostMapping("/manager/member/edit/{id}")
    public String editMember(@PathVariable("id") Integer id,
                             @RequestParam("firstName") String firstName,
                             @RequestParam("lastName") String lastName,
                             @RequestParam("phoneNum") Integer phoneNum,
                             @RequestParam("address") String address,
                             @RequestParam("role") String role) {
        memberService.updateMemberInfo(id, firstName, lastName, phoneNum, address, role);
        return "redirect:/manager";
    }

    @PostMapping("/manager/member/terminated/{id}")
    public String terminatedMember(@PathVariable("id") Integer id) {
        memberService.terminatedMember(id);
        return "redirect:/manager";
    }

    @PostMapping("/manager/member/restore/{id}")
    public String restoreMember(@PathVariable("id") Integer id) {
        memberService.restoreMember(id);
        return "redirect:/manager";
    }
}

