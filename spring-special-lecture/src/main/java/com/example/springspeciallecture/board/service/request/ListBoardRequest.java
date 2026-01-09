package com.example.springspeciallecture.board.service.request;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@RequiredArgsConstructor
public class ListBoardRequest {
	final private Integer page;
	final private Integer perPage;
}
