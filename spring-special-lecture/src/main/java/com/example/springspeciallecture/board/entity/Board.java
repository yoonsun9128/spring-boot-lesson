package com.example.springspeciallecture.board.entity;

import com.example.springspeciallecture.account_profile.entity.AccountProfile;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@ToString
@NoArgsConstructor
public class Board {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long boardId;

	private String title;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "account_profile_id", nullable = false)
	private AccountProfile writer;

	private String content;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm", timezone = "Asia/Seoul")
	@CreationTimestamp
	private LocalDateTime createDate;

	//생성자
	public Board(String title, AccountProfile writer, String content) {
		this.title = title;
		this.writer = writer;
		this.content = content;
	}
}
