package com.hello.replies.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hello.common.util.AuthUtil;
import com.hello.common.vo.AjaxResponse;
import com.hello.replies.service.ReplyService;
import com.hello.replies.vo.ReplyDeleteRequestVO;
import com.hello.replies.vo.ReplyRecommendRequestVO;
import com.hello.replies.vo.ReplyRegistRequestVO;
import com.hello.replies.vo.ReplyUpdateRequestVO;
import com.hello.replies.vo.ReplyVO;

import jakarta.validation.Valid;

//@Controller
//@ResponseBody
@PreAuthorize("isAuthenticated()")
@RestController // (@Controller + @ResponseBody)
@RequestMapping("/ajax")
public class ReplyController {

    @Autowired
    private ReplyService replyService;
    
    // http://localhost:8080/reply/{boardId}
    @PreAuthorize("hasAuthority('REPLY_READ_LIST')")
    @GetMapping("/reply/{boardId}")
    public AjaxResponse getAllReplies(@PathVariable int boardId) {
    	List<ReplyVO> replyList = this.replyService.getAllReplies(boardId);
    	return new AjaxResponse(replyList);
    }
    
    // http://localhost:8080/reply/{boardId}
    @PreAuthorize("hasAuthority('REPLY_CREATE')")
    @PostMapping("/reply/{boardId}")
    public AjaxResponse doCreateNewReply(
    			@Valid ReplyRegistRequestVO replyRegistRequestVO,
    			BindingResult bindingResult,
    			@PathVariable int boardId
    		) {
    	
    	if (bindingResult.hasErrors()) {
    		List<ObjectError> allErrors = bindingResult.getAllErrors();
    		
    		Map<String, String> errorMap = new HashMap<>();
    		for (ObjectError error: allErrors) {
    			String message = error.getDefaultMessage();
    			String fieldName = "";
    			
    			if (error instanceof FieldError fieldError) {
    				fieldName = fieldError.getField();
    			}
    			
    			errorMap.put(fieldName, message);
    		}
    		
    		return new AjaxResponse(HttpStatus.BAD_REQUEST.value() , errorMap);
    	}
    	
    	replyRegistRequestVO.setBoardId(boardId);
    	replyRegistRequestVO.setEmail(AuthUtil.getEmail());
    	
    	boolean isCreate = this.replyService.createNewReply(replyRegistRequestVO);
    	
    	return new AjaxResponse(HttpStatus.OK.value(), isCreate);
    }
    
    // http://localhost:8080/reply/delete/{boardId}/{replyId}
    @PreAuthorize("hasAuthority('REPLY_DELETE')")
    @GetMapping("/reply/delete/{boardId}/{replyId}")
    public AjaxResponse doDeleteOneReply(
    			@PathVariable int boardId,
    			@PathVariable int replyId
    		) {
    	ReplyDeleteRequestVO replyDeleteRequestVO = new ReplyDeleteRequestVO();
    	replyDeleteRequestVO.setBoardId(boardId);
    	replyDeleteRequestVO.setReplyId(replyId);
    	replyDeleteRequestVO.setEmail(AuthUtil.getEmail());
    	
    	boolean isDelete = this.replyService.deleteOneReply(replyDeleteRequestVO);
    	
    	return new AjaxResponse(isDelete);
    }
    
    @PreAuthorize("hasAuthority('REPLY_UPDATE')")
    @PostMapping("/reply/modify/{boardId}/{replyId}")
    public AjaxResponse doModifyOneReply(
    			@PathVariable int boardId,
    			@PathVariable int replyId,
    			@Valid ReplyUpdateRequestVO replyUpdateRequestVO,
    			BindingResult bindingResult
    		) {
    	
    	if (bindingResult.hasErrors()) {
    		List<ObjectError> allErrors = bindingResult.getAllErrors();
    		
    		Map<String, String> errorMap = new HashMap<>();
    		for (ObjectError error: allErrors) {
    			String message = error.getDefaultMessage();
    			String fieldName = "";
    			
    			if (error instanceof FieldError fieldError) {
    				fieldName = fieldError.getField();
    			}
    			
    			errorMap.put(fieldName, message);
    		}
    		
    		return new AjaxResponse(HttpStatus.BAD_REQUEST.value() , errorMap);
    	}
    	
    	replyUpdateRequestVO.setBoardId(boardId);
    	replyUpdateRequestVO.setReplyId(replyId);
    	replyUpdateRequestVO.setEmail(AuthUtil.getEmail());
    	
    	boolean isUpdate = this.replyService.modifyOneReply(replyUpdateRequestVO);
    	return new AjaxResponse(isUpdate);
    }
    
    @PreAuthorize("hasAuthority('REPLY_RECOMMEND')")
    @GetMapping("/reply/recommend/{boardId}/{replyId}")
    public AjaxResponse doRecommendOneReply(
    			@PathVariable int boardId,
    			@PathVariable int replyId
    		) {
    	
    	ReplyRecommendRequestVO replyRecommendRequestVO = new ReplyRecommendRequestVO();
    	replyRecommendRequestVO.setBoardId(boardId);
    	replyRecommendRequestVO.setReplyId(replyId);
    	replyRecommendRequestVO.setEmail(AuthUtil.getEmail());
    	
    	int recommendCount = this.replyService.recommendOneReply(replyRecommendRequestVO);
    	return new AjaxResponse(recommendCount);
    }

}









