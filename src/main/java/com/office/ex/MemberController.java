package com.office.ex;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("*.mem")
public class MemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public MemberController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		String nextPage = "";
		
		switch (command) {
		case "/signup_form.mem":
			nextPage = "signup_form.jsp";
			
			break;
			
		case "/signup_confirm.mem":
			nextPage = "signup_ok.jsp";
			
			MemberService memberService = new MemberService();
			int resultForSingUp = memberService.signUpConfirm(request, response);
			
			if (resultForSingUp <= 0) {
				nextPage = "signup_ng.jsp";
			}
			
			break;
			
		case "/signin_form.mem":
			nextPage = "signin_form.jsp";
			
			break;
			
		case "/signin_confirm.mem":
			nextPage = "signin_ok.jsp";
			
			MemberService memberService2 = new MemberService();
			int resultForSingIn = memberService2.signInConfirm(request, response);
			
			if (resultForSingIn <= 0) {
				nextPage = "signin_ng.jsp";
			}
			
			break;
			
		case "/index_member.mem":
			nextPage = "index_member.jsp";
			
			break;
			
		case "/modify_signin_form.mem":
			nextPage = "modify_signin_form.jsp";
			
			break;
		
		case "/modify_signin_confirm.mem":
			nextPage = "modify_form.jsp";
			
			MemberService memberService3 = new MemberService();
			int resultForModifySingIn = memberService3.signInConfirm(request, response);
			
			if (resultForModifySingIn <= 0) {
				nextPage = "modify_signin_ng.jsp";
			}
			
			break;
			
		case "/modify_confirm.mem":
			nextPage = "modify_ok.jsp";
			
			MemberService memberService30 = new MemberService();
			int resultForModify = memberService30.modify(request, response);
			
			if (resultForModify <= 0) {
				nextPage = "modify_ng.jsp";
			}
			
			break;
			
		case "/delete_form.mem":
			nextPage = "delete_form.jsp";
			
			break;
			
		case "/delete_confirm.mem":
			nextPage = "delete_ok.jsp";
			
			MemberService memberService4 = new MemberService();
			int resultForDelMem = memberService4.delMemConfirm(request, response);
			
			if (resultForDelMem <= 0) {
				nextPage = "delete_ng.jsp";
			}
			
			break;
			
		default:
			break;
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}

}
