package com.book2.DTO;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardDTO {

	private long id;
	private String title;
	private String detail;
	private String user;
	private LocalDateTime createdAt;


}
