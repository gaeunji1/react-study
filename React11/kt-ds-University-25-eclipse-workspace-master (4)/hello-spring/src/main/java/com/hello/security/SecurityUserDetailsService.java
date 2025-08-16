package com.hello.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.hello.member.dao.MemberDao;
import com.hello.member.vo.MembersVO;

/**
 * 요청한 로그인 이메일로 회원의 정보를 조회하는 기능.
 */
public class SecurityUserDetailsService implements UserDetailsService {

	private MemberDao memberDao;
	
	public void setMemberDao(MemberDao memberDao) {
		this.memberDao = memberDao;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		MembersVO membersVO = this.memberDao.selectOneMemberBy(username);
		
		if (membersVO == null) {
			// 조회된 사용자가 없음.
			throw new UsernameNotFoundException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
		UserDetails userDetails = new SecurityUser(membersVO);
		return userDetails;
	}

}










