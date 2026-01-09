package com.example.springspeciallecture.board.controller.request_form;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.List;

@Getter
@ToString
@RequiredArgsConstructor
public class ListBoardRequestForm {
	final private Integer page;
	final private Integer perPage;

	public ListBoardRequest toListBoardRequest() {
		return new ListBoardRequest(page, perPage);
	}
}
