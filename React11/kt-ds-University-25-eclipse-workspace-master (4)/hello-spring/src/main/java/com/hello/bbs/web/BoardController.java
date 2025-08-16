package com.hello.bbs.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.hello.bbs.service.BoardService;
import com.hello.bbs.vo.BoardDeleteRequestVO;
import com.hello.bbs.vo.BoardListVO;
import com.hello.bbs.vo.BoardSearchRequestVO;
import com.hello.bbs.vo.BoardUpdateRequestVO;
import com.hello.bbs.vo.BoardVO;
import com.hello.bbs.vo.BoardWriteRequestVO;
import com.hello.common.util.AuthUtil;
import com.hello.member.vo.MembersVO;

import jakarta.validation.Valid;

@PreAuthorize("isAuthenticated()")
@Controller
public class BoardController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BoardController.class);
	
	@Autowired
	private BoardService boardService;

	// http://localhost:8080/board/list?pageNo=0&listSize=20
	// @Secured("ROLE_ADMIN")
	@PreAuthorize("hasAuthority('BOARD_READ_LIST')") // @Secured와 동일한 역할 수행 + SecurityEL 을 사용할 수 있다!
	@GetMapping("/board/list")
	public String viewBoardList(Model model, BoardSearchRequestVO boardSearchRequestVO) {
		
		LOGGER.trace("/board/list 를 방문했습니다.");
		LOGGER.debug("/board/list 를 방문했습니다.");
		LOGGER.info("/board/list 를 방문했습니다.");
		LOGGER.warn("/board/list 를 방문했습니다.");
		LOGGER.error("/board/list 를 방문했습니다.");
		
		BoardListVO boardListVO = this.boardService.getBoardList(boardSearchRequestVO);
		model.addAttribute("boardList", boardListVO);
		model.addAttribute("pagination", boardSearchRequestVO);

		return "board/boardlist";
	}

	@PreAuthorize("hasAuthority('BOARD_CREATE')")
	@GetMapping("/board/write")
	public String viewBoardWritePage() {
		return "board/boardwrite";
	}

	@PreAuthorize("hasAuthority('BOARD_CREATE')")
	@PostMapping("/board/write")
	public String doBoardWrite(
				@Valid // BoardWriteRequestVO의 파라미터 검사를 요청한다.
				@ModelAttribute // Spring Form Taglib를 사용할 때만 작성. 
				BoardWriteRequestVO boardWriteRequestVO,
				BindingResult bindingResult, // @Valid 검사의 결과를 받아온다.
				Model model
			) {

		// 에러가 있을 때(유효성검사의 에러) 게시글을 등록하면 안된다.
		// 사용자에게 잘못 입력했음을 알려주어야 한다.
		// 사용자가 입력했던 모든 내용들을 글쓰기페이지로 다 보내주어야 한다.
		// 에러의 내용도 보내주어야 한다. --> 자동전송.
		if (bindingResult.hasErrors()) {
			model.addAttribute("userWriteBoard", boardWriteRequestVO);
			return "board/boardwrite";
		}
		
		boardWriteRequestVO.setEmail(AuthUtil.getEmail());
		
		boolean isCreated = this.boardService.createNewBoard(boardWriteRequestVO);

		if (isCreated) {
			/*
			 * HTTP Status Code : 302 Found Location: http://localhost:8080/board/list
			 */
			return "redirect:/board/list";
		}

		// 절대 실행되지 않는 케이스.
		return "board/boardwrite";
	}

	// 1. Query string parameter
	// /board/view?id=3
	@PreAuthorize("hasAuthority('BOARD_READ')")
	@GetMapping("/board/view")
	public String viewBoardDetailPageUseQueryStringParameter(@RequestParam int id, Model model) {
		BoardVO boardVO = this.boardService.getOneBoard(id, true);
		model.addAttribute("boardVO", boardVO);

		return "board/boardview";
	}

	// 2. Path Variable Parameter
	// /board/view/3
	@PreAuthorize("hasAuthority('BOARD_READ')")
	@GetMapping("/board/view/{id}")
	public String viewBoardDetailPageUserPathVariable(@PathVariable int id, Model model) {
		BoardVO boardVO = this.boardService.getOneBoard(id, true);
		model.addAttribute("boardVO", boardVO);

		return "board/boardview";
	}

	@PreAuthorize("hasAuthority('BOARD_DELETE')")
	@GetMapping("/board/delete/{id}")
	public String doDeleteOneBoard(@PathVariable int id
			) {
		
		BoardDeleteRequestVO boardDeleteRequestVO = new BoardDeleteRequestVO();
		boardDeleteRequestVO.setId(id);
		boardDeleteRequestVO.setEmail(AuthUtil.getEmail());
		
		boolean isSuccess = this.boardService.deleteOneBoard(boardDeleteRequestVO);

		if (isSuccess) {
			return "redirect:/board/list";
		}

		// 절대 실행될 수 없는 코드.
		return "redirect:/board/view/" + id;
	}

	@PreAuthorize("hasAuthority('BOARD_UPDATE')")
	@GetMapping("/board/modify/{id}")
	public String viewBoardUpdatePage(
				@PathVariable int id, Model model
			) {
		BoardVO boardVO = this.boardService.getOneBoard(id, false);
		
//		if ( !boardVO.getEmail().equals(AuthUtil.getEmail()) ) {
//			return "redirect:/board/list";
//		}
		
		model.addAttribute("boardVO", boardVO);
		return "board/boardmodify";
	}

	@PreAuthorize("hasAuthority('BOARD_UPDATE')")
	@PostMapping("/board/modify/{id}")
	public String doBoardUpdate(@PathVariable int id, BoardUpdateRequestVO boardUpdateRequestVO
			) {
		
		boardUpdateRequestVO.setEmail( AuthUtil.getEmail() );
		
		boolean isSuccess = this.boardService.updateOneBoard(boardUpdateRequestVO);
		
		if (isSuccess) {
			return "redirect:/board/view/" + id;
		}
		
		return "redirect:/board/list";
	}

}
