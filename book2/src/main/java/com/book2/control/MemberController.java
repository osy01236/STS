package com.book2.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import com.book2.DTO.MemberDTO;
import com.book2.Repository.MemberRepository;



@Controller
public class MemberController {
	
	//4단계
	@Autowired
	MemberRepository memberRepository;
	
	@GetMapping("/member/list")
	public String user(Model model) {
		
		model.addAttribute("list", memberRepository.selectAll());
		
		return "member/list";
	}
	
	
	
	
	//2단계
	@GetMapping("/member/save")
	public String save(MemberDTO memberDTO) {
		System.out.println(memberDTO.getName());
		System.out.println(memberDTO.getAge());
		System.out.println(memberDTO.getEmail());
		
		//4단계 
		memberRepository.save(memberDTO);
		
		return "member/form";
	}
	
	
	
	//1단계 
	@GetMapping("/member/form")
	public String inputPage(Model model) {
		
		//2단계
		model.addAttribute("memberDTO", new MemberDTO());
		return "member/form";
	}
}
