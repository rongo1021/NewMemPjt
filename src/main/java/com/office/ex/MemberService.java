package com.office.ex;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MemberService {

	public int signUpConfirm(HttpServletRequest request, HttpServletResponse response) {

		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		String memMail = request.getParameter("memMail");
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail);
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertMewMember(memberDto);
		
		if (result > 0) {
			System.out.println("SUCCESS");
		} else {
			System.out.println("FAIL");
		}
		
		return result;
	}

	public int signInConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		
		MemberDto memberDto = new MemberDto(memId, memPw, null);
		MemberDao memberDao = new MemberDao();
		
		MemberDto selectedMemberDto = memberDao.selectMemberByMemIdAndMemPw(memberDto);
		int result = 0;
		
		if (selectedMemberDto != null) {
			System.out.println("SUCCESS");
			result = 1;
		} else {
			System.out.println("FAIL");
		}
		
		return result;
		
	}
	
	public int modify(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		String memMail = request.getParameter("memMail");
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail);
		MemberDao memberDao = new MemberDao();
		int result = memberDao.updateByMemId(memberDto);
		
		if (result > 0) {
			System.out.println("SUCCESS");
			
		} else {
			System.out.println("FAIL");
			
		}
		
		return result;
		
	}

	public int delMemConfirm(HttpServletRequest request, HttpServletResponse response) {

		String memId = request.getParameter("memId");
		String memPw = request.getParameter("memPw");
		
		MemberDto memberDto = new MemberDto(memId, memPw, null);
		MemberDao memberDao = new MemberDao();
		
		int result = memberDao.deleteMemberByMemIdAndMemPw(memberDto);
		
		if (result > 0) {
			System.out.println("SUCCESS");
			
		} else {
			System.out.println("FAIL");
		}
		
		return result;
		
	}

}
