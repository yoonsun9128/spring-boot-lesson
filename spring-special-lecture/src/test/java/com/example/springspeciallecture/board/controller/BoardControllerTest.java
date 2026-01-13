package com.example.springspeciallecture.board.controller;

import com.example.springspeciallecture.account.entity.Account;
import com.example.springspeciallecture.account_profile.entity.AccountProfile;
import com.example.springspeciallecture.board.controller.request_form.ListBoardRequestForm;
import com.example.springspeciallecture.board.controller.response_form.ListBoardResponseForm;
import com.example.springspeciallecture.board.entity.Board;
import com.example.springspeciallecture.board.service.BoardService;
import com.example.springspeciallecture.board.service.BoardServiceTests;
import com.example.springspeciallecture.board.service.response.ListBoardResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) //쓸데없는걸 할필요가 없어진다..?
public class BoardControllerTest {

	private static final Logger log = LoggerFactory.getLogger(BoardControllerTest.class);
	@InjectMocks
	private  BoardController boardController;

	@Mock
	private BoardService boardService;

	@Test
	//백로그
	void 인증되지_않은_사용자의_게시물_리스트_요청() {
		//내가 아닌 다른사람들이 행위를 한거를 인지하기 위해 사용자가 필요함
		Account otherAccount = BoardServiceTests.createAccountWithId(150L);
		AccountProfile otherAccountProfile = BoardServiceTests.createAccountProfileWithIdAndAccount(200L, otherAccount);

		// 게시물이 무엇을 표한할 것이냐?
		Board board = new Board("테스트 제목", otherAccountProfile, "테스트 목적의 내용");
		//특정 값을 셋팅해주기 위해
		ReflectionTestUtils.setField(board,"boardId", 1L);
		ReflectionTestUtils.setField(board, "createDate", LocalDateTime.of(2026,1,8,21,0,0));

		List<Board> boardList = List.of(board);
		Long totalItems = 1L;
		Integer totalPages = 1;

		//BoardResponse xxx_function(BoardRequest); -- controller 구성 및 기대값
		ListBoardResponse response = new ListBoardResponse(boardList, totalItems, totalPages); //왜 1,1을 넣은것일까...? => 페이지내 몇개의 정보가 있는가, 만일 천만개의 데이터를 다 가지고 올수 없기 때문에 그걸 미리 제한을 해준것

		// 이런식으로 test를 미리 작성해두면 어떻게 project를 구성해야 하는지를 알 수가 있다.

		 when(boardService.list(any())).thenReturn(response);

		 Integer requestPageNumber = 1;
		 Integer requestPageItems = 10;
		 ListBoardRequestForm requestForm = new ListBoardRequestForm(requestPageNumber, requestPageItems);
		 ListBoardResponseForm responseForm = boardController.boardList(requestForm);

		 assertEquals(totalItems, responseForm.getTotalItmes());
		 assertEquals(totalPages, responseForm.getTotalPages());
		 assertEquals(1, responseForm.getBoardList().size());

		 Map<String, Object> boardMap = responseForm.getBoardList().get(0);
		 assertEquals(board.getBoardId(), boardMap.get("board"));
		 assertEquals(board.getTitle(), boardMap.get("title"));
		 assertEquals(board.getContent(), boardMap.get("content"));
		 log.info("check : {}", otherAccountProfile.getNickname());
		 log.info("check2: {}", boardMap.get("nickname"));
		 assertEquals(otherAccountProfile.getNickname(), boardMap.get("nickname"));
	}
}
