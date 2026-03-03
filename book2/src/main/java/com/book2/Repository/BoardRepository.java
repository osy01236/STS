package com.book2.Repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.book2.DTO.BoardDTO;

@Mapper
public interface BoardRepository {

	public int save(BoardDTO board);
	
	public List<BoardDTO> findAll();

	//id 로 게시글 조회 (BoardDTO를 Id로 조회)
	BoardDTO findById(long id);
}
