package com.book2.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.book2.DTO.MemberDTO;

@Mapper
public interface MemberRepository {

	public int save(MemberDTO memberDTO);
	
	public List<MemberDTO> selectAll();
}
