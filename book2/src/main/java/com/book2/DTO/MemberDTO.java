package com.book2.DTO;



import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class MemberDTO {
	private long id;
	private String name;
	private int age;
	private String email;
	private LocalDateTime createdAt;
	
}
