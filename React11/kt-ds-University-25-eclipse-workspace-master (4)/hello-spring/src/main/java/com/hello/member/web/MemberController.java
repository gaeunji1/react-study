package com.hello.member.web;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.hello.common.util.AuthUtil;
import com.hello.common.vo.AjaxResponse;
import com.hello.member.service.MemberService;
import com.hello.member.vo.MemberRegistRequestVO;

import jakarta.validation.Valid;

@Controller
public class MemberController {

	private static final Logger LOGGER = LoggerFactory.getLogger(MemberController.class);
	
    @Autowired
    private MemberService memberService;
    
    @PreAuthorize("!isAuthenticated()")
    @GetMapping("/member/regist")
    public String viewMemberRegistPage() {
    	return "member/memberregist";
    }
    
    @PreAuthorize("!isAuthenticated()")
    @PostMapping("/member/regist")
    public String doMemberRegist(
    		@Valid @ModelAttribute MemberRegistRequestVO memberRegistRequestVO,
    		BindingResult bindingResult,
    		Model model
		) {
    	
    	// 파라미터 유효성 검사.
    	if (bindingResult.hasErrors()) {
    		model.addAttribute("userInputRegist", memberRegistRequestVO);
    		return "member/memberregist";
    	}
    	
    	// 비밀번호와 비밀번호 재 입력이 같은지 확인.
    	String password = memberRegistRequestVO.getPassword();
    	String confirmPassword = memberRegistRequestVO.getConfirmPassword();
    	if ( ! password.equals(confirmPassword)) {
    		model.addAttribute("errorMessage", "비밀번호가 일치하지 않습니다.");
    		model.addAttribute("userInputRegist", memberRegistRequestVO);
    		return "member/memberregist";
    	}
    	
    	
    	// 이상없으면 Service 호출.
//    	try {
    		this.memberService.createNewMember(memberRegistRequestVO);
//    	}
//    	catch(IllegalArgumentException iae) {
//    		// 이미 존재하는 이메일
//    		model.addAttribute("emailErrorMessage", iae.getMessage());
//    		model.addAttribute("userInputRegist", memberRegistRequestVO);
//    		return "member/memberregist";
//    	}
    	
    	return "redirect:/member/login";
    }
    
    // http://localhost:8080/member/available?email=test01@gmail.com
    @PreAuthorize("!isAuthenticated()")
    @ResponseBody // 응답 데이터를 JSON으로 바꿔준다.
    @GetMapping("/member/available")
    public AjaxResponse checkAvailableEmail(@RequestParam String email) {
    	
    	boolean duplicated = this.memberService.checkDuplicateEmail(email);
    	
    	Map<String, Object> resultMap = new HashMap<>();
    	resultMap.put("available", !duplicated);
    	
    	return new AjaxResponse(resultMap);
    }
    
    @PreAuthorize("!isAuthenticated()")
    @GetMapping("/member/login")
    public String viewLoginPage() {
    	return "member/memberlogin";
    }
    
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/member/do-logout")
    public String doLogout() {
    	
    	String email = AuthUtil.getEmail();
    	boolean logoutSuccess = memberService.doLogout(email);
    	if (logoutSuccess) {
    		AuthUtil.logout();
    	}
    	
    	return "redirect:/board/list";
    }
    
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/member/mypage")
    public String viewMyPage(Model model ) {
    	model.addAttribute("loginUser", AuthUtil.getMember());
    	return "member/mypage";
    }
    
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/member/delete-me")
    public String doDeleteMe() {
    	boolean success = this.memberService.doDeleteMe(AuthUtil.getEmail());
    	
    	if (success) {
    		AuthUtil.logout();
    		return "redirect:/member/success-delete-me";
    	}
    	
    	return "redirect:/member/fail-delete-me";
    }
    
    @PreAuthorize("!isAuthenticated()")
    @GetMapping("/member/{result}-delete-me")
    public String viewDeleteResultPage(@PathVariable String result) {
    	if ( !result.toLowerCase().equals("success") && !result.toLowerCase().equals("fail") ) {
    		return "error/404";
    	}
    	return "member/" + result + "deleteme";
    }
    
    
}

















