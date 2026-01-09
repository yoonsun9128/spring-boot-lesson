package com.example.springspeciallecture.board.controller.response_form;

import com.example.springspeciallecture.board.service.response.ListBoardResponse;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public class ListBoardResponseForm {

	final private List<Map<String, Object>> boardList;
	final private Integer totalItmes;
	final private Integer totalPages;

	public static ListBoardResponseForm from(List<ListBoardResponse> boardResponses, Integer totalItmes, Integer totalPages) {
		List<Map<String, Object>> combinedBoardList = boardResponses.stream()
				.flatMap(response -> response.getBoardWithNickname().stream())
				.collect(Collectors.toList()); //list로 받는다

		return new ListBoardResponseForm(combinedBoardList, totalItmes, totalPages);
	}
}
