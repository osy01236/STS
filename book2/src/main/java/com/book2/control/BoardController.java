package com.book2.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.book2.DTO.BoardDTO;
import com.book2.Repository.BoardRepository;

@Controller
public class BoardController {
	
	@Autowired
	BoardRepository boardRepository;
	
	
	
	
	
	@GetMapping("/entire")
	public String entire(long id, Model model) {
		
		BoardDTO board = boardRepository.findById(id);
		
		model.addAttribute("board",board);
		
		if(board == null) {
			model.addAttribute("error","존재하지 않는 게시글입니다.");
			return "board/entire";
		}
		
		return "board/entire";
	}
	
	
	@GetMapping("/list")
	public String list(Model model) {
		List<BoardDTO> boardList = boardRepository.findAll();
		
		model.addAttribute("list",boardList);
		
		return "board/list";
	}
	
	
	
	
	@GetMapping("/save")
	public String save(BoardDTO boardDTO, Model model) {
		
		boardRepository.save(boardDTO);
		
		model.addAttribute("boardDTO", new BoardDTO()); // 입력 초기화
		model.addAttribute("message", "등록이 완료되었습니다.");
		model.addAttribute("list", boardRepository.findAll());
		
		return "board/save";
	
	}
	
	
	@GetMapping("/insert")
	public String insert(Model model) {
		model.addAttribute("boardDTO", new BoardDTO());
		model.addAttribute("list", boardRepository.findAll());
		
		return "board/board";
	}
}
