package com.hello.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	@ExceptionHandler(MemberRegistException.class)
	public String viewMemberRegistExceptionPage(
				MemberRegistException mre, 
				Model model
			) {
		LOGGER.error(mre.getMessage(), mre);
		
		model.addAttribute("emailErrorMessage", mre.getMessage());
		model.addAttribute("userInputRegist", mre.getMemberRegistRequestVO());
		return "member/memberregist";
	}
	
	@ExceptionHandler(PageNotFoundException.class)
	public String viewPageNotFoundExceptionPage(
				PageNotFoundException pnfe,
				Model model
			) {
		LOGGER.error(pnfe.getMessage(), pnfe);
		
		model.addAttribute("cause", pnfe.getMessage());
		return "error/404";
	}
	
	@ExceptionHandler(NotExistsException.class)
	public String viewNotExistsExceptionpage(
				NotExistsException nee,
				Model model
			) {
		
		LOGGER.error(nee.getMessage(), nee);
		model.addAttribute("cause", nee.getMessage());
		return "error/404";
	}
	
	@ExceptionHandler(NoHandlerFoundException.class)
	public String viewNoHandlerFoundExceptionPage() {
		return "error/404";
	}
	
	@ExceptionHandler(AuthorizationDeniedException.class)
	public String viewAccessDeniedExceptionPage(
				AuthorizationDeniedException ade) {
		return "error/403";
	}
	
	@ExceptionHandler(RuntimeException.class)
	public String viewOtherExceptionPage(RuntimeException re) {
		LOGGER.error(re.getMessage(), re);
		return "error/500";
	}
	
}
















